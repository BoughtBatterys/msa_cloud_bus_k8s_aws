package com.example.user.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration  // pre-loading
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        // 평문으로 들어오는 password를 BCrypt 알고리즘으로 해싱해주는 코드
        // 스프링 시큐리티가 기본적으로 사용하고 있는 알고리즘 방식이 BCrypt
        return new BCryptPasswordEncoder();
    }  

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{ // 말그대로 filter 가 순차적으로 실행되는 연쇄
        System.out.println(">>>> user filter chain ");
        // 이미 api-gateway에서 인증이 완료된 상태이므로, 이렇게 간단하게만 작성
        http.csrf(csrf -> csrf.disable()) // Cross-Site Request Forgery(사이트 위변조)를 diable해준 것, REST API 기반에서는 이걸 걸어준다.
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // session을 사용하는 곳이라면 무력화 하는 것

        return http.build();
    }
}
