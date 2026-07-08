package com.example.shopmohinh.mapper;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.dto.request.BillUpdateRequest;
import com.example.shopmohinh.dto.response.BillDetailResponse;
import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.entity.Bill;
import com.example.shopmohinh.entity.BillDetailEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface BillDetailMapper {
    BillDetailResponse toResponse(BillDetailEntity detailEntity);

}
