package com.jpmc.midascore.component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.listener.KafkaMessageListenerContainer;
import org.springframework.kafka.support.serializer.DelegatingByTopicDeserializer;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TopicHandler {

    @Value("${general.kafka-topic}")
    public String topic;
    public KafkaMessageListenerContainer<String, String> listenerContainer;
    public DelegatingByTopicDeserializer deserializer;
    public String messages;

    public TopicHandler() { }

    public boolean listen() {
        this.listenerContainer.start();
        return this.listenerContainer.isRunning();
    }

    public void deserialize() {
//        while (listen()) {
//
//        }
//
//        this.deserializer.deserialize(this.topic, )
    }
}
