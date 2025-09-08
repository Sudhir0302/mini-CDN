package com.sudhir03.edge_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Cache
{
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("test")
    public String test(){
        return "edge-service testtt";
    }

    @PostMapping("setdata")
    public void setData(@RequestParam String name)
    {
        redisTemplate.opsForValue().set(name,"testtt");
    }

    @GetMapping("getdata")
    @Cacheable(value ="users",key ="#key")
    public String getData(@RequestParam int key)
    {
        String res=restTemplate.getForObject("http://localhost:8081/getUser?id="+key,String.class);
//       return redisTemplate.opsForValue().get(key);
        System.out.println("Origin service: "+res);
        return res;
    }
}
