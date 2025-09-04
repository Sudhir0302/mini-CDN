package com.sudhir03.origin_service.repo;

import com.sudhir03.origin_service.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepo extends JpaRepository<User, Integer> {
}
