package com.example.shopmohinh.service.impl;

import com.example.shopmohinh.constant.Contant;
import com.example.shopmohinh.dto.projection.StatisticResult;
import com.example.shopmohinh.dto.response.statitic.StatisticResponse;
import com.example.shopmohinh.mapper.StatisticMapper;
import com.example.shopmohinh.repository.BillRepository;
import com.example.shopmohinh.repository.ProductRepository;
import com.example.shopmohinh.repository.UserRepository;
import com.example.shopmohinh.service.StatisticService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.shopmohinh.constant.Contant.Statistic.PRODUCT_STATUS_INACTIVE;
import static com.example.shopmohinh.constant.Contant.User.ACTIVE;

@Service
@Slf4j
@RequiredArgsConstructor
public class StatisticServiceImpl implements StatisticService {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final BillRepository billRepository;
    private final StatisticMapper statisticMapper;

    public StatisticResponse getStatistic(String type) {
        return switch (type) {
            case Contant.Statistic.USER -> this.getCountTotalUsers();
            case Contant.Statistic.PRODUCT -> this.getCountTotalProducts();
            default -> null;
        };
    }
    public List<StatisticResult> getStatisticBills(String type) {
        return switch (type) {
            case Contant.Statistic.STATISTIC_BILL_90_DAYS -> this.getStatistic90Days();
            case Contant.Statistic.STATISTIC_BILL_6_MONTHS -> this.getStatistic6Months();
            case Contant.Statistic.STATISTIC_BILL_3_YEARS -> this.getStatistic3Years();
            default -> null;
        };
    }

    private StatisticResponse getCountTotalUsers() {
        Integer totalUser = userRepository.countAllByStatusAndDeleted(ACTIVE, false);
        log.info("totalUser: {}", totalUser);
        return statisticMapper.mapTotalUsers(totalUser);
    }

    private StatisticResponse getCountTotalProducts() {
        Integer totalProducts = productRepository.countAllByStatusNotAndDeleted(PRODUCT_STATUS_INACTIVE, false);
        log.info("totalProducts: {}", totalProducts);
        return statisticMapper.mapTotalProducts(totalProducts);
    }

    private List<StatisticResult> getStatistic90Days() {
        List<StatisticResult> statistic = billRepository.getStatistic90Days();
        log.info("Statistic bills: {}", statistic);
        return statistic;
    }

    private List<StatisticResult> getStatistic6Months() {
        List<StatisticResult> statistic = billRepository.getStatistic6Months();
        log.info("Statistic bills: {}", statistic);
        return statistic;
    }

    private List<StatisticResult> getStatistic3Years() {
        List<StatisticResult> statistic = billRepository.getStatistic3Years();
        log.info("Statistic bills: {}", statistic);
        return statistic;
    }
}
