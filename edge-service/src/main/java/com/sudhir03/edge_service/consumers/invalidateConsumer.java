package com.sudhir03.edge_service.consumers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class invalidateConsumer
{
    @Autowired
    private StringRedisTemplate redisTemplate;

    @KafkaListener(topics="origin-service",groupId = "edge-service")
    public void consume(Integer id)
    {
        System.out.println("received: "+id);
        redisTemplate.delete("users::"+id);
    }
}
