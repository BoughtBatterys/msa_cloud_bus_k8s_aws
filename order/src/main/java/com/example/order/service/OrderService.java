package com.example.order.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.order.dao.OrderRepository;
import com.example.order.domain.dto.OrderRequestDTO;
import com.example.order.domain.dto.OrderResponseDTO;
import com.example.order.domain.dto.ProductResponseDTO;
import com.example.order.domain.entity.Order;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;



@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductOpenFeignService productOpenFeignService;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    
    
    /*
        * Client(path: /order/create) -> 주문요청
        * orderfeignKafkaCreate() 실행
        * Feign 상품 조회(동기방식)
        * 재고 여부 확인
        * kafka를 이용해서 토픽(메시지)을 발행
        * kafka 토픽(kafkaTemplate.send())을 발행
        * kafka broker에 메시지 저장
        * product-service에서 수신(kafkaListener)하여 stockConsumer() 호출
        * 재고감소 구현(비동기: kafka니까) -> stockConsumer()에서 구현
    */
    // Feign 통신이 실패했을 때, fallback 메서드를 호출하도록 하는 어노테이션(일종의 트랜잭션 관리)
    // MSA 기반에서는 Transactional 어노테이션이 제대로 동작하지 않기 때문에, CircuitBreaker 어노테이션을 사용해서 트랜잭션 관리를 해야 함
    // 하나의 서비스에서 여러 동기통신을 사용할 때, 트랜잭션 관리가 필요하다면 CircuitBreaker 어노테이션을 사용
    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackProductService")
    public OrderResponseDTO orderFeignKafkaCreate(OrderRequestDTO request, String email) {
        System.out.println(">>>> order service orderFeignKafkaCreate");
    
        System.out.println(">>>> 재고 유무 판단을 위해서 product-service Feign 통신");
        // 재고 파악을 위해서 product에서 가져오되, 동기 통신을 사용하는 이유는 재고가 있는지 없는지 판단을 해야하기 때문에, 재고가 있는지 없는지 판단하기 전에 다음 로직이 실행되면 안되기 때문에 동기 통신을 사용해야 함
        ProductResponseDTO product = productOpenFeignService.getProductId(request.getProductId(), email);
        System.out.println(">>>> Feign 통신 결과 : " + product.getStockQty());

        if(product.getStockQty() < request.getQty()){
            throw new RuntimeException(">>>> 재고부족");
        }else{
            System.out.println(">>>> oreder service kafka 토픽 발행");
            kafkaTemplate.send("update-stock-topic", request);
        }
        Order order = orderRepository.save(request.toEntity(email));
        
        return OrderResponseDTO.fromEntity(order);
    }
    /*
        * circuit breaker에서 fallback 메서드로 사용할 메서드 작성(CircuitBreaker 어노테이션에서 fallbackMethod 속성에 작성한 메서드 이름과 동일하게 작성해야 함)
        * fallback 메서드의 작성 규칙은 CircuitBreaker 어노테이션이 붙은 메서드의 매개변수와 동일하게 작성해야 함 + Throwable 매개변수 추가(예외가 발생했을 때, 예외 정보를 받아올 수 있도록)
    */
    public void fallbackProductService(OrderRequestDTO request, String email, Throwable throwable) {
        throw new RuntimeException("서비스 지연으로 에러발생함... 다시 시도해 주세요" );        
        // 예외가 발생했을 때, fallback 메서드에서 어떤 처리를 할지 작성하면 됨
        // 예를 들어, 재고가 부족하다는 메시지를 반환하거나, 다른 로직을 수행할 수 있음
    }
}
