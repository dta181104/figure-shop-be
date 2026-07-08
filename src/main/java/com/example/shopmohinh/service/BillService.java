package com.example.shopmohinh.service;

import com.example.shopmohinh.dto.request.BillCreateProductRequest;
import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.dto.request.BillUpdateRequest;
import com.example.shopmohinh.dto.response.BillDetailResponse;
import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.dto.search.BillSearch;
import com.example.shopmohinh.entity.Bill;
import com.example.shopmohinh.dto.response.UserResponse;
import com.example.shopmohinh.entity.BillDetailEntity;
import com.example.shopmohinh.entity.Product;
import com.example.shopmohinh.exception.AppException;
import com.example.shopmohinh.exception.ErrorCode;
import com.example.shopmohinh.mapper.BillDetailMapper;
import com.example.shopmohinh.mapper.BillMapper;
import com.example.shopmohinh.repository.BillDetailRepository;
import com.example.shopmohinh.repository.BillRepository;
import com.example.shopmohinh.entity.enumeration.BillStatus;
import com.example.shopmohinh.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import static com.example.shopmohinh.constant.Constant.PaymentMethod.COD;
import static com.example.shopmohinh.constant.Constant.PaymentMethod.MOMO;
import static com.example.shopmohinh.constant.Constant.PaymentMethod.VNPAY;



@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BillService {
    BillRepository billRepository;
    BillMapper billMapper;
    UserService userService;
    BillDetailRepository billDetailRepository;
    BillDetailMapper billDetailMapper;
    ProductRepository productRepository;

    @PreAuthorize("hasAuthority('CREATE_BILL')")
    @Transactional
    public BillResponse createBill(BillCreateRequest request) {
        if (request.getProducts() == null || request.getProducts().isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_CANNOT_BE_EMPTY);
        }

        if (request.getPaymentId() == null) {
            throw new AppException(ErrorCode.PAYMENT_METHOD_CANNOT_BE_EMPTY);
        }

        if (!request.getPaymentId().equals(COD) && !request.getPaymentId().equals(MOMO) && !request.getPaymentId().equals(VNPAY)) {
            throw new AppException(ErrorCode.INVALID_PAYMENT_METHOD);
        }

        request.getProducts().sort(Comparator.comparing(BillCreateProductRequest::getProductId));

        BigDecimal totalMoney = calculateTotalMoney(request.getProducts());

        String billStatus = BillStatus.WAITING_FOR_CONFIRMATION.getValue();
         if (request.getPaymentId().equals(MOMO) || request.getPaymentId().equals(VNPAY)) {
            billStatus = BillStatus.WAITING_FOR_PAYMENT.getValue();
        }

        Bill bill = billMapper.toBill(request);
        bill.setTotalMoney(totalMoney.floatValue());

        Bill top1 = billRepository.getTop1();

        bill.setCode(generateNextBillCode());

        bill.setStatus(billStatus);
        bill.setDeleted(false);
        bill.setCreatedDate(LocalDateTime.now());

        String userName;
        try {
             userName = userService.getMyInfo().getUsername();
             bill.setCreatedBy(userName);
        } catch (Exception e) {
             userName = "SYSTEM";
             bill.setCreatedBy("SYSTEM");
        }

        List<BillDetailEntity> detailEntities = new ArrayList<>();
        BillDetailEntity lastDetail = billDetailRepository.getTop1();

        Bill savedBill = billRepository.save(bill);
        for (BillCreateProductRequest item : request.getProducts()) {
            Product product = productRepository.findByIdWithLock(item.getProductId())
                    .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

            if (product.getQuantity() < item.getQuantity()) {
                // Nếu không đủ hàng, ném lỗi để Transaction rollback ngay lập tức
                throw new AppException(ErrorCode.OUT_OF_STOCK);
            }

            BigDecimal price = product.getPrice() == null ? BigDecimal.ZERO : product.getPrice();

            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.save(product);

            BillDetailEntity detail = new BillDetailEntity();
            detail.setCode(genBillDetailCode(lastDetail));
            detail.setQuantity(item.getQuantity());
            detail.setPrice(price.floatValue());
            detail.setProduct(product);
            detail.setBill(savedBill);
            detail.setCreatedDate(savedBill.getCreatedDate());
            detail.setCreatedBy(userName);
            detail.setDeleted(false);
            detailEntities.add(detail);
            lastDetail = detail;
        }

        savedBill.setTotalMoney(bill.getTotalMoney());
        billRepository.save(savedBill);

        List<BillDetailEntity> savedDetails = billDetailRepository.saveAll(detailEntities);
        BillResponse response = billMapper.toBillResponse(savedBill);
        response.setBillDetails(savedDetails.stream().map(billDetailMapper::toResponse).toList());
        return response;
    }

    @PreAuthorize("hasAuthority('SHOW_BILL')")
    public Page<BillResponse> getAllBills(BillSearch request) {
        Pageable pageable = PageRequest.of(request.getPageIndex() - 1, request.getPageSize());
        return billRepository.findAll(pageable).map(billMapper::toBillResponse);
    }

    @PreAuthorize("hasAuthority('SHOW_BILL') or (hasAuthority('SHOW_MY_BILL') and @billSecurity.isOwner(#id))")
    public BillResponse getBillById(Long id) {
        Bill bill = getBillOrThrow(id);
        List<BillDetailEntity> detailEntities = billDetailRepository.findByBillId(bill.getId());
        List<BillDetailResponse> detailResponses = detailEntities.stream().map(billDetailMapper::toResponse).toList();
        BillResponse response = billMapper.toBillResponse(bill);
        response.setBillDetails(detailResponses);
        return response;
    }

    @PreAuthorize("hasAuthority('SHOW_BILL') or (hasAuthority('SHOW_MY_BILL') and @billSecurity.isMyCustomerId(#request.customerId))")
    public Page<BillResponse> getBillsByCustomerId(BillSearch request) {
        Pageable pageable = PageRequest.of(request.getPageIndex() - 1, request.getPageSize());
        return billRepository.findByCustomerId(request.getCustomerId(), pageable)
                .map(billMapper::toBillResponse);
    }

    @PreAuthorize("hasAuthority('UPDATE_BILL') or (hasAuthority('UPDATE_MY_BILL') and @billSecurity.isOwner(#id))")
    @Transactional
    public BillResponse updateBill(Long id, BillUpdateRequest request) {
        Bill bill = getBillOrThrow(id);

        validateStatus(request.getStatus());

        boolean isAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(a -> a.getAuthority().equals("UPDATE_BILL"));

        if (isAdmin) {
            billMapper.updateBill(bill, request);
            applyAdminStatusTransition(bill, request.getStatus());
        } else {
            applyUserCancelTransition(bill);
        }

        applyUpdatedAuditFields(bill);

        return billMapper.toBillResponse(billRepository.save(bill));
    }

    @PreAuthorize("hasAuthority('DELETE_BILL')")
    public void deleteBill(Long id) {
        Bill bill = getBillOrThrow(id);

        // Soft delete
        bill.setDeleted(true);
        billRepository.save(bill);
    }

    private Bill getBillOrThrow(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.BILL_NOT_FOUND));
    }

    @Transactional
    public void updateBillStatus(Long id, String status) {
        Bill bill = getBillOrThrow(id);

        if (bill.getStatus().equals(BillStatus.WAITING_FOR_PAYMENT.getValue())) {
            validateStatus(status);

            applyAdminStatusTransition(bill, status);

            applyUpdatedAuditFields(bill);

            billRepository.save(bill);
        }
    }

    private String generateNextBillCode() {
        Bill top1 = billRepository.getTop1();

        // Nếu chưa có, bắt đầu từ BILL0001
        if (top1 == null || top1.getCode() == null) {
            return "BILL0001";
        }

        String currentCode = top1.getCode();

        String prefix = currentCode.replaceAll("\\d+", "");
        String numberPart = currentCode.replaceAll("\\D+", "");

        try {
            int nextNumber = Integer.parseInt(numberPart) + 1;

            return prefix + String.format("%04d", nextNumber);
        } catch (NumberFormatException e) {
            return prefix + "0001";
        }
    }

    private void applyAdminStatusTransition(Bill bill, String targetStatus) {
        int current = Integer.parseInt(bill.getStatus());
        int target = Integer.parseInt(targetStatus);

        if (current == target) {
            throw new AppException(ErrorCode.BILL_STATUS_TRANSITION_NOT_ALLOWED);
        }
        // Logic chặn chuyển trạng thái không hợp lệ
        if (current >= 5 || target < current) {
            throw new AppException(ErrorCode.BILL_STATUS_TRANSITION_NOT_ALLOWED);
        }

        if (targetStatus.equals(BillStatus.CANCELED.getValue())) {
            restoreStock(bill);
        }

        bill.setStatus(targetStatus);
    }

    private void applyUserCancelTransition(Bill bill) {
        int current = Integer.parseInt(bill.getStatus());
        // Chỉ cho phép hủy khi đang Chờ thanh toán (1) hoặc Chờ xác nhận (2)
        if (current < 1 || current > 2) {
            throw new AppException(ErrorCode.BILL_STATUS_TRANSITION_NOT_ALLOWED);
        }

        restoreStock(bill);

        bill.setStatus(BillStatus.CANCELED.getValue());
    }

    private void applyUpdatedAuditFields(Bill bill) {
        bill.setUpdatedDate(LocalDateTime.now());
        try {
            UserResponse me = userService.getMyInfo();
            bill.setUpdatedBy(me.getUsername());
        } catch (Exception ignored) {}
    }

    private void validateStatus(String status) {
        // Check xem status gửi lên có tồn tại trong Enum không
        if (BillStatus.fromValue(status) == null) {
            throw new AppException(ErrorCode.INVALID_BILL_STATUS);
        }
    }

    private String genBillDetailCode(BillDetailEntity lastDetail) {
        String defaultCode = "BILL_DETAIL_1";
        if (lastDetail == null || lastDetail.getCode() == null) {
            return defaultCode;
        }

        String code = lastDetail.getCode().trim();
        int index = code.length() - 1;
        while (index >= 0 && Character.isDigit(code.charAt(index))) {
            index--;
        }

        if (index == code.length() - 1) {
            return defaultCode;
        }

        String prefix = code.substring(0, index + 1);
        String numberPart = code.substring(index + 1);
        return prefix + (Integer.parseInt(numberPart) + 1);
    }

    public BigDecimal calculateTotalMoney(List<BillCreateProductRequest> products) {
        BigDecimal total = BigDecimal.ZERO;
        for (BillCreateProductRequest item : products) {
            if (item == null || item.getProductId() == null || item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new AppException(ErrorCode.PRODUCT_CANNOT_BE_EMPTY);
            }

            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

            BigDecimal price = product.getPrice() == null ? BigDecimal.ZERO : product.getPrice();
            total = total.add(price.multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        return total;
    }

    private void restoreStock(Bill bill) {
        if (bill.getStatus().equals(BillStatus.CANCELED.getValue())) {
            return;
        }

        List<BillDetailEntity> details = billDetailRepository.findByBillId(bill.getId());
        for (BillDetailEntity detail : details) {
            Product product = productRepository.findByIdWithLock(detail.getProduct().getId())
                    .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

            // Cộng lại số lượng đã mua
            product.setQuantity(product.getQuantity() + detail.getQuantity());
            productRepository.save(product);
        }
    }
}
