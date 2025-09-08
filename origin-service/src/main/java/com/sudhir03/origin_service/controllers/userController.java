package com.sudhir03.origin_service.controllers;

import com.sudhir03.origin_service.models.User;
import com.sudhir03.origin_service.producers.InvalidateProducer;
import com.sudhir03.origin_service.services.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
public class userController
{
    @Autowired
    userService userService;

    @Autowired
    InvalidateProducer invalidateProducer;

    @PostMapping("signup")
    public ResponseEntity<?> signup(@RequestBody User user)
    {
        userService.signup(user);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    @GetMapping("getUser")
    public ResponseEntity<?> getUser(@RequestParam int id)
    {
        User user=userService.getUser(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @DeleteMapping("delete")
    public ResponseEntity<?> delete(@RequestParam int id)
    {
        userService.delete(id);
        invalidateProducer.send("origin-service",id);
        return new ResponseEntity<>("success",HttpStatus.OK);
    }
}
