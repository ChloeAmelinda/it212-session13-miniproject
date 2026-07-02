package com.example.miniprojectss13.repository;

import com.example.miniprojectss13.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = {"user", "items", "items.product"})
    @Query("select o from Order o where o.id = :id")
    Optional<Order> findByIdWithItems(@Param("id") Long id);

    @EntityGraph(attributePaths = {"user", "items", "items.product"})
    @Query("select o from Order o where o.id = :id and o.user.id = :userId")
    Optional<Order> findByIdAndUserIdWithItems(@Param("id") Long id, @Param("userId") Long userId);

    @Query("""
            select distinct o from Order o
            join fetch o.items i
            join fetch i.product
            join fetch o.user
            where o.id = :id
            """)
    Optional<Order> findByIdWithItemsJoinFetch(@Param("id") Long id);

    @Query("""
            select coalesce(sum(o.totalAmount), 0)
            from Order o
            where o.paymentStatus = 'PAID'
              and o.orderedAt between :from and :to
            """)
    BigDecimal sumRevenue(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("""
            select count(o)
            from Order o
            where o.paymentStatus = 'PAID'
              and o.orderedAt between :from and :to
            """)
    Long countPaidOrders(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}
