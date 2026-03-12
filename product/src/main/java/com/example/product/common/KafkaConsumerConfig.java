package com.example.product.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;




@Configuration
public class KafkaConsumerConfig {
    @Value("${spring.kafka.bootstrap-servers}")
    private String kafkaServers;    
    @Value("${spring.kafka.consumer.group-id}")
    private String kafkaGroupId;
    @Value("${spring.kafka.consumer.auto-offset-reset}")
    private String kafkaAutoOffsetReset;

    @Bean
    // 메시지 받는 곳 => ConsumerFactory
    public ConsumerFactory<String, Object> consumerFactory() {
        Map<String, Object> configs = new HashMap<>();
            // Kafka 서버 주소
            configs.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServers);
            // 그룹 아이디
            configs.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaGroupId);
            // 오프셋 리셋 설정
            configs.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, kafkaAutoOffsetReset);
            // 키와 벨류로들어오는 메시지의 직렬화 방식 설정 (StringDeserializer)
            configs.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
            // 벨류의 직렬화 방식 설정 (StringDeserializer) -> 어짜피 JSON 형태로 오니까 키 벨류 전부 문자열로 받아짐
            configs.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return new DefaultKafkaConsumerFactory<>(configs);
    }
}
