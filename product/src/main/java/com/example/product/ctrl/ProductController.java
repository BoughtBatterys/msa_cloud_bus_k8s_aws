package com.example.product.ctrl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product.domain.dto.ProductRequestDTO;
import com.example.product.domain.dto.ProductResponseDTO;
import com.example.product.service.ProductService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestHeader("X-USER-Email") String email,
                                    ProductRequestDTO request) {
        System.out.println(">>>> product ctrl path : /create");
        System.out.println(">>>> params : " + request);
        System.out.println(">>>> X-USER-Email : " + email);

        ProductResponseDTO response = productService.productCreate(request, email);       
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> getProductId(@PathVariable("productId") Long productId,
                                         @RequestHeader("X-USER-Email") String email) {

        System.out.println(">>>> product ctrl path : /{productId}");
        System.out.println(">>>> X-USER-Email : " + email);
        System.out.println(">>>> product ctrl - order-service feign과 연동");
        ProductResponseDTO response = productService.productRead(productId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<ProductResponseDTO>> getProducts() {
        // List<ProductResponseDTO> products = productService.getProducts();
        return ResponseEntity.ok().build();
    }
    
    
}
