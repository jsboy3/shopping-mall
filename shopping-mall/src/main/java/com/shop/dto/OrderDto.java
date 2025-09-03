package com.shop.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    
    private Long id;
    
    private Long userId;
    
    private String username;
    
    private List<OrderItemDto> orderItems;
    
    private String status;
    
    private Integer totalAmount;
    
    private String shippingAddress;
    
    private LocalDateTime orderDate;
    
    private LocalDateTime updatedAt;
}
