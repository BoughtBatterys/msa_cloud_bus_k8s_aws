package com.example.order.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;



@Configuration
public class KafkaProducerConfig {
    @Value("${spring.kafka.bootstrap-servers}")
    private String kafkaServers;    

    @Bean
    // 메시지 받는 곳 => ConsumerFactory
    public ProducerFactory<String, Object> producerFactory() {
        Map<String, Object> configs = new HashMap<>();
            // Kafka 서버 주소
            configs.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServers);
            // 키와 벨류로들어오는 메시지의 직렬화 방식 설정 (StringSerializer)
            configs.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
            // 벨류의 직렬화 방식 설정 (StringSerializer) -> 어짜피 JSON 형태로 오니까 키 벨류 전부 문자열로 받아짐
            // ProducerFactory<String, Object> 이러한 형태이므로, value는 Object로 받아지므로 JsonSerializer로 직렬화 방식 설정
            // 쉽게 생각하면 Object인 부분은 JsonSerializer로 직렬화해서 보내겠다라는 의미
            configs.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

            // configs.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServers);
            // configs.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
            // configs.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return new DefaultKafkaProducerFactory<>(configs);
    }
    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
