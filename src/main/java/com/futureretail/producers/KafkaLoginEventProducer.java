package com.futureretail.producers;

import com.futureretail.dto.event.LoginEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaLoginEventProducer implements LoginEventProducer {

    @Override
    public void send(LoginEvent event) {
        log.info("Sending login event to Kafka: {}", event);
    }
}
