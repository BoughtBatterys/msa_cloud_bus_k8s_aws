package com.example.product.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="MSA_PRODUCT_TBL")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Product{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer price;
    private Integer stockQty;

    @Column(nullable = false)
    private String email; // 상품 등록한 사람의 이메일(참조가 안되니까 Join이 아닌 일반 컬럼으로)

    public void updateStockQty(int stockQty){
        this.stockQty = this.stockQty - stockQty;
    }
}
