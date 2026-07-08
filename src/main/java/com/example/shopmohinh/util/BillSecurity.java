package com.example.shopmohinh.util;

import com.example.shopmohinh.repository.BillRepository;
import com.example.shopmohinh.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component("billSecurity")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BillSecurity {

    BillRepository billRepository;
    UserService userService;

    public boolean isOwner(Long billId) {
        // 1. Lấy thông tin User hiện tại
        Long currentUserId;
        try {
            currentUserId = userService.getMyInfo().getId();
        } catch (Exception e) {
            return false;
        }

        // 2. Tìm bill và kiểm tra customer_id
        return billRepository.findById(billId)
                .map(bill -> Objects.equals(bill.getCustomerId(), currentUserId))
                .orElse(false);
    }

    public boolean isMyCustomerId(Long customerId) {
        try {
            Long currentUserId = userService.getMyInfo().getId();
            return Objects.equals(customerId, currentUserId);
        } catch (Exception e) {
            return false;
        }
    }

}
