package com.Naveen.Sportsmart.JavaSpringboot.service.interf;


import com.Naveen.Sportsmart.JavaSpringboot.dto.OrderRequest;
import com.Naveen.Sportsmart.JavaSpringboot.dto.Response;
import com.Naveen.Sportsmart.JavaSpringboot.enums.OrderStatus;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

public interface OrderItemService {
    Response placeOrder(OrderRequest orderRequest);
    Response updateOrderItemStatus(Long orderItemId, String status);
    Response filterOrderItems(OrderStatus status, LocalDateTime startDate, LocalDateTime endDate, Long itemId, Pageable pageable);
}
