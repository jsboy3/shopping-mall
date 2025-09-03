package com.shop.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    
    private Long id;
    
    @NotBlank(message = "상품명은 필수입니다")
    private String name;
    
    private String description;
    
    @NotNull(message = "가격은 필수입니다")
    @Positive(message = "가격은 양수여야 합니다")
    private Integer price;
    
    @NotNull(message = "재고는 필수입니다")
    @Positive(message = "재고는 양수여야 합니다")
    private Integer stock;
    
    private String imageUrl;
    
    @NotNull(message = "카테고리는 필수입니다")
    private String category;
}
