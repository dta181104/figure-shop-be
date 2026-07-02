package com.example.shopmohinh.controller;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.dto.request.BillUpdateRequest;
import com.example.shopmohinh.dto.response.ApiResponse;
import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.dto.search.BillSearch;
import com.example.shopmohinh.service.impl.BillService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BillController {
    BillService billService;

    @PostMapping
    public ApiResponse<BillResponse> createBill(@RequestBody BillCreateRequest request) {
        return ApiResponse.<BillResponse>builder()
                .result(billService.createBill(request))
                .build();
    }

    @GetMapping
    public ApiResponse<Page<BillResponse>> getAllBills(
            @RequestParam(value = "pageIndex", required = false, defaultValue = "1") int pageIndex,
            @RequestParam(value = "pageSize", required = false, defaultValue = "10") int pageSize) {
        BillSearch billSearch = new BillSearch();
        billSearch.setPageIndex(pageIndex);
        billSearch.setPageSize(pageSize);

        return ApiResponse.<Page<BillResponse>>builder()
                .result(billService.getAllBills(billSearch))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<BillResponse> getBillById(@PathVariable Long id) {
        return ApiResponse.<BillResponse>builder()
                .result(billService.getBillById(id))
                .build();
    }

    @GetMapping("/user/{customerId}")
    public ApiResponse<Page<BillResponse>> getBillsByCustomerId(
            @PathVariable Long customerId,
            @RequestParam(value = "pageIndex", required = false, defaultValue = "1") int pageIndex,
            @RequestParam(value = "pageSize", required = false, defaultValue = "10") int pageSize) {
        BillSearch billSearch = new BillSearch();
        billSearch.setCustomerId(customerId);
        billSearch.setPageIndex(pageIndex);
        billSearch.setPageSize(pageSize);

        return ApiResponse.<Page<BillResponse>>builder()
                .result(billService.getBillsByCustomerId(billSearch))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<BillResponse> updateBill(@PathVariable Long id, @RequestBody BillUpdateRequest request) {
        return ApiResponse.<BillResponse>builder()
                .result(billService.updateBill(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return ApiResponse.<Void>builder().build();
    }
}
