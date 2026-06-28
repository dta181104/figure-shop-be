package com.example.shopmohinh.service;

import com.example.shopmohinh.dto.projection.StatisticResult;
import com.example.shopmohinh.dto.response.statitic.StatisticResponse;

import java.util.List;

public interface StatisticService {
    StatisticResponse getStatistic(String type);

    List<StatisticResult> getStatisticBills(String type);
}
