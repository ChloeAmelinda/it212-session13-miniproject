package com.example.miniprojectss13.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class RevenueResponse {

    private LocalDate fromDate;
    private LocalDate toDate;
    private Long totalOrders;
    private BigDecimal totalRevenue;
}
