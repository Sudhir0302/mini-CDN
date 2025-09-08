package com.sudhir03.origin_service.services;

import com.sudhir03.origin_service.models.User;
import com.sudhir03.origin_service.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class userService
{
    @Autowired
    userRepo userRepo;

    public boolean signup(User user)
    {
        userRepo.save(user);
        return true;
    }

    public User getUser(int id)
    {
        Optional<User> user=userRepo.findById(id);
        return user.get();
    }

    public void delete(int id)
    {
        userRepo.deleteById(id);
    }
}
