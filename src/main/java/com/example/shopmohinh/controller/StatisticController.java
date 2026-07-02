package com.example.shopmohinh.controller;

import com.example.shopmohinh.dto.projection.StatisticResult;
import com.example.shopmohinh.dto.response.ApiResponse;
import com.example.shopmohinh.dto.response.SizeResponse;
import com.example.shopmohinh.dto.response.statitic.StatisticResponse;
import com.example.shopmohinh.service.StatisticService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/statistic")
@Slf4j
@AllArgsConstructor
public class StatisticController {
    private final StatisticService statisticService;

    @GetMapping
    public ApiResponse<StatisticResponse> getStatistic(String type) {
        log.info("start statistic get by {}", type);
        return ApiResponse.<StatisticResponse>builder()
                .result(statisticService.getStatistic(type))
                .build();
    }
    @GetMapping("/bills")
    public ApiResponse<List<StatisticResult>> getStatisticBills(String type) {
        log.info("start statistic bills get by {}", type);
        return ApiResponse.<List<StatisticResult>>builder()
                .result(statisticService.getStatisticBills(type))
                .build();
    }
}
