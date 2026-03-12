package com.example.user.ctrl;

import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.domain.dto.UserRequestDTO;
import com.example.user.domain.dto.UserResponseDTO;
import com.example.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@RequestBody UserRequestDTO request){
        System.out.println(">>>> blog / user ctrl path : /signin");
        System.out.println(">>>> params : " + request);

        Map<String, Object> map = userService.signIn(request);

        System.out.println(">>>> blog /response body : /login" + (UserResponseDTO)map.get("response"));
        System.out.println(">>>> blog /response at   : /login" + (String)map.get("access"));
        System.out.println(">>>> blog /response rt   : /login" + (String)map.get("refresh"));
        
    
        System.out.println(">>>> response body : "+ map.get("response"));
        // header가 아닌 cookie로 토큰을 전달하는 방법도 있음, 보통은 header로 전달하는 방식이 더 일반적임
        HttpHeaders headers = new HttpHeaders();
        
        headers.add("Authorization", "Bearer "+(String)(map.get("access")) ) ;
        headers.add("Refresh-Token", (String)(map.get("refresh")) ) ;
        headers.add("Access-Control-Expose-Headers","Authorization, Refresh-Token");

        headers.add("Access-Controll", "Bearer " + (String)(map.get("access")));
        return ResponseEntity
                .status(HttpStatus.OK)
                .headers(headers) // header 심는 방식
                .body((String)(map.get("access")));
    }

}
