package com.WorldcupEmailSender.models.DAOS;

import com.WorldcupEmailSender.models.entities.Teams;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamsDao extends JpaRepository<Teams,Long> {
    boolean existsByName(String name);
}
