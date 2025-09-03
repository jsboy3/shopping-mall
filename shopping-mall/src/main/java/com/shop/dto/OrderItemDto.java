package com.shop.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    
    private Long id;
    
    private Long productId;
    
    private String productName;
    
    private Integer quantity;
    
    private Integer unitPrice;
    
    private Integer totalPrice;
}
