package com.example.order.domain.dto;

import com.example.order.domain.entity.Order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Builder
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDTO {
    private Long productId;
    private Integer qty;

    public Order toEntity(String email) {
        return Order.builder( )
                    .qty(this.qty)
                    .productId(this.productId)
                    .email(email)
                    .build();
    }    
}
