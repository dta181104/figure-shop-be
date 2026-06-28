package com.example.shopmohinh.service.impl;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.dto.request.BillUpdateRequest;
import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.dto.search.BillSearch;
import com.example.shopmohinh.entity.Bill;
import com.example.shopmohinh.exception.AppException;
import com.example.shopmohinh.exception.ErrorCode;
import com.example.shopmohinh.mapper.BillMapper;
import com.example.shopmohinh.repository.BillRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BillService {
    BillRepository billRepository;
    BillMapper billMapper;
    UserService userService;

    @PreAuthorize("hasAuthority('CREATE_BILL')")
    public BillResponse createBill(BillCreateRequest request) {
        Bill bill = billMapper.toBill(request);
        
        Bill top1 = billRepository.getTop1();
        if (top1 == null || top1.getCode() == null) {
            bill.setCode("HD1");
        } else {
            String code = top1.getCode();
            bill.setCode(code.substring(0, 2) + (Integer.parseInt(code.substring(2)) + 1));
        }

        bill.setStatus("Chờ xác nhận");
        bill.setDeleted(false);
        bill.setCreatedDate(LocalDateTime.now());
        
        try {
             String userName = userService.getMyInfo().getUsername();
             bill.setCreatedBy(userName);
        } catch (Exception e) {
             bill.setCreatedBy("SYSTEM");
        }

        return billMapper.toBillResponse(billRepository.save(bill));
    }

    @PreAuthorize("hasAuthority('SHOW_BILL')")
    public Page<BillResponse> getAllBills(BillSearch request) {
        Pageable pageable = PageRequest.of(request.getPageIndex() - 1, request.getPageSize());
        return billRepository.findAll(pageable).map(billMapper::toBillResponse);
    }

    @PreAuthorize("hasAuthority('SHOW_BILL')")
    public BillResponse getBillById(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED)); // Consider creating a specific error code for bill
        return billMapper.toBillResponse(bill);
    }

    @PreAuthorize("hasAuthority('SHOW_BILL')")
    public Page<BillResponse> getBillsByCustomerId(BillSearch request) {
        Pageable pageable = PageRequest.of(request.getPageIndex() - 1, request.getPageSize());
        return billRepository.findByCustomerId(request.getCustomerId(), pageable)
                .map(billMapper::toBillResponse);
    }

    @PreAuthorize("hasAuthority('UPDATE_BILL')")
    public BillResponse updateBill(Long id, BillUpdateRequest request) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        billMapper.updateBill(bill, request);
        bill.setUpdatedDate(LocalDateTime.now());
        
        try {
             String userName = userService.getMyInfo().getUsername();
             bill.setUpdatedBy(userName);
        } catch (Exception e) {
             // Handle case where user might not be logged in or other issues
        }

        return billMapper.toBillResponse(billRepository.save(bill));
    }

    @PreAuthorize("hasAuthority('DELETE_BILL')")
    public void deleteBill(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        
        // Soft delete
        bill.setDeleted(true);
        billRepository.save(bill);
    }
}
