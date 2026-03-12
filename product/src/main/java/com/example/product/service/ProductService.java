package com.example.product.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.product.dao.ProductRepository;
import com.example.product.domain.dto.ProductRequestDTO;
import com.example.product.domain.dto.ProductResponseDTO;
import com.example.product.domain.dto.ProductUpdateDTO;
import com.example.product.domain.entity.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponseDTO productCreate(ProductRequestDTO request, String email){
        System.out.println(">>>> Product Service productCreate");    
        Product entity = productRepository.save(request.toEntity(email));
        return ProductResponseDTO.fromEntity(entity);
    }

    public ProductResponseDTO productRead(long productId){
        System.out.println(">>>> Product Service productRead");
        Product entity = productRepository.findById(productId)
                            .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductResponseDTO.fromEntity(entity);
    }

    /*
        * KafkaListener는 카프카에서 메시지를 소비하는 역할을 하는 메서드에 붙이는 어노테이션입니다. 
        * topics 속성에는 구독할 카프카 토픽의 이름을 지정하고, groupId 속성에는 이 리스너가 속할 컨슈머 그룹의 ID를 지정합니다. 
        * 이렇게 하면 해당 토픽에 새로운 메시지가 게시될 때마다 이 메서드가 호출되어 메시지를 처리할 수 있습니다.
        * Producer쪽에서 topic 이름은 "update-stock-topic"으로 지정했으므로, Consumer쪽에서도 동일한 topic 이름으로 지정해야 함
        * message는 JSON 형태로 전달되는데, JACKSON 라이브러리가 자동으로 String 형태의 JSON 메시지를 자바 객체로 변환해줌 by ObjectMapper(JSON -> DTO)
        * 메시지가 게시되면, 자동으로 stockConsumer 메서드가 호출되어 재고를 업데이트 하는 형태
        * 메시지가 왜 String인가? 서로 다른 서버이기 때문에 직렬화를 통해 메시지를 전달하는데, JSON 형태로 메시지가 전달되므로 String 형태로 받는 것
    */
    @KafkaListener(topics = "update-stock-topic", groupId = "product-group")
    public void stockConsumer(String message){
        System.out.println(">>>> Product Service stockConsumer");
        System.out.println(">>>> message : " + message);
        ObjectMapper mapper = new ObjectMapper();
        ProductUpdateDTO productUpdateDTO = null;
        try{
            // mapper를 통해서 JSON 형태의 메시지를 ProductUpdateDTO 객체로 변환
            productUpdateDTO = mapper.readValue(message, ProductUpdateDTO.class);
            Product product = productRepository.findById(productUpdateDTO.getProductId())
                                .orElseThrow(() -> new RuntimeException("Product not found with id: "));
            product.updateStockQty(productUpdateDTO.getQty());
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
