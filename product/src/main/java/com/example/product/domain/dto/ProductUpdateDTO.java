// order에서 넘어온 데이터를 받아서 상품의 재고를 업데이트하는 곳에 사용하는 DTO입니다. 상품의 id와 주문 수량이 담겨 있습니다.
// 그러므로 order에서의 DTO와 필드명이 동일해야 합니다. (productId, qty)

package com.example.product.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateDTO {
    private long productId; 
    private Integer qty;
}
