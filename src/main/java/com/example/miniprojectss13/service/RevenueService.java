package com.example.miniprojectss13.service;

import com.example.miniprojectss13.dto.RevenueResponse;
import com.example.miniprojectss13.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class RevenueService {

    private final OrderRepository orderRepository;

    @Transactional(readOnly = true)
    public RevenueResponse getRevenue(LocalDate fromDate, LocalDate toDate) {
        LocalDate actualFrom = fromDate == null ? LocalDate.now().withDayOfMonth(1) : fromDate;
        LocalDate actualTo = toDate == null ? LocalDate.now() : toDate;

        LocalDateTime from = actualFrom.atStartOfDay();
        LocalDateTime to = actualTo.atTime(LocalTime.MAX);

        BigDecimal totalRevenue = orderRepository.sumRevenue(from, to);
        Long totalOrders = orderRepository.countPaidOrders(from, to);

        return RevenueResponse.builder()
                .fromDate(actualFrom)
                .toDate(actualTo)
                .totalOrders(totalOrders)
                .totalRevenue(totalRevenue)
                .build();
    }
}
