package com.example.order.ctrl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order.domain.dto.OrderRequestDTO;
import com.example.order.domain.dto.OrderResponseDTO;
import com.example.order.service.OrderService;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import java.util.Enumeration;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody OrderRequestDTO request,
                                    @RequestHeader(value ="X-USER-Email", required = false) String email) {    
        System.out.println(">>>> order ctrl path : /create");
        System.out.println("params : " + request);
        System.out.println(">>>> X-USER-Email : " + email);
        OrderResponseDTO response = orderService.orderFeignKafkaCreate(request, email);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
}
