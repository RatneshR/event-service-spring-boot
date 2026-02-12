package com.rr.app.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/* The @Configuration annotation is a Spring Framework annotation used to mark a class as a source of bean definitions. */
@Configuration
public class KafkaConfig {
    /*
    * @Configuration: Marks this class as a configuration class
        @Bean: The ordersTopic() method produces a bean that Spring will manage
        Returns NewTopic: This bean can be injected into other classes that need to configure Kafka topics */
    public static final String TOPIC_ORDERS = "orders";

    @Bean
    public NewTopic ordersTopic() {
        return new NewTopic(TOPIC_ORDERS, 1, (short)1);
    }
}
