package com.WorldcupEmailSender.models.DAOS;

import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersDao extends JpaRepository<Users,Long> {
    boolean existsByName(String name);

    boolean existsByEmail(String email);

    Optional<Users> findByName(String userName);
}
