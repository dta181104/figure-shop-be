package com.example.shopmohinh.mapper;

import com.example.shopmohinh.dto.response.statitic.StatisticResponse;
import lombok.extern.log4j.Log4j2;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
@Log4j2
public abstract class StatisticMapper {
    public StatisticResponse mapTotalUsers(Integer totalUsers) {
        StatisticResponse statisticResponse = new StatisticResponse();
        statisticResponse.setTotalUsers(totalUsers);
        return statisticResponse;
    }

    public StatisticResponse mapTotalProducts(Integer totalProducts) {
        StatisticResponse statisticResponse = new StatisticResponse();
        statisticResponse.setTotalProducts(totalProducts);
        return statisticResponse;
    }
}
