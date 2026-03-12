package com.example.order.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.example.order.common.OpenFeignConfig;
import com.example.order.domain.dto.ProductResponseDTO;


/*
    * OpenFeign을 사용하기 위해서는 @FeignClient 어노테이션을 붙여줘야 함
    * name 속성에는 호출할 서비스의 이름을 적어주면 됨
    * configuration 속성에는 OpenFeignConfig 클래스를 지정해주면 됨
    * k8s에서는 @FeignClient(name = "product-service", url = "http://product-service:8080", configuration = OpenFeignConfig.class) 이렇게 작성해야 함
     * http://product-service:8080 -> product-service는 k8s에서 서비스 이름, 8080은 포트 번호
     * k8s에서는 서비스 이름을 통해서 호출할 서비스를 찾기 때문에 http://product-service:8080 이렇게 작성해야 함
     * 모놀리틱에서는 http://localhost:8080/product-service 이렇게 작성해야 함
*/
@FeignClient(name = "product-service")
public interface ProductOpenFeignService {
    // product-service쪽에 있는 Controller의 GetMapping과 동일하게 작성해야 함
    /*
        * 이 서비스에서  product-service의 /product/{productId} API를 호출할 때, ResponseEntity<ProductResponseDTO> 형태로 응답을 받겠다는 의미
            * responseEntity에서 body 부분이 ProductResponseDTO였으므로 ProductResponseDTO로 반환 타입을 작성해주면 됨
            * 즉, 반환 타입을 작성할 때, 연결된 Controller의 반환의 body 부분이 어떤 타입인지 보고 작성해주면 됨
        * 이 메서드와 동일한 형태로 product-service의 Controller에 GetMapping이 작성되어 있어야 함
    */
    @GetMapping("/product/{productId}")
    public ProductResponseDTO getProductId(@PathVariable("productId") Long productId,
                                           @RequestHeader("X-USER-Email") String email);  
}
