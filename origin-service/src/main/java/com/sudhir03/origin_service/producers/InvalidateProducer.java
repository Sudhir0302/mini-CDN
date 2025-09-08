package com.sudhir03.origin_service.producers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class InvalidateProducer
{
    @Autowired
    private KafkaTemplate<String,Integer>kafkaTemplate;

    public void send(String topic,int id)
    {
        kafkaTemplate.send(topic,id);
    }
}
