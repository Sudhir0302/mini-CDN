package com.sudhir03.origin_service.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class test
{
    @GetMapping("/test")
    public String test(){
        return "hello from origin test";
    }
}
