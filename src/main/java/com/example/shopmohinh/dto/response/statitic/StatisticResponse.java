package com.example.shopmohinh.dto.response.statitic;

import com.example.shopmohinh.dto.projection.StatisticResult;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StatisticResponse{
    private Integer totalUsers;
    private Integer totalProducts;
}
