package com.example.shopmohinh.mapper;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.dto.request.BillUpdateRequest;
import com.example.shopmohinh.dto.response.BillResponse;
import com.example.shopmohinh.entity.Bill;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface BillMapper {
    Bill toBill(BillCreateRequest request);

    BillResponse toBillResponse(Bill bill);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "totalMoney", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateBill(@MappingTarget Bill bill, BillUpdateRequest request);
}
