package com.api.schedule_v1.repository;

import com.api.schedule_v1.domain.entities.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfessionalRepository extends JpaRepository<Professional, Long> {

    @Query("SELECT p FROM Professional p JOIN FETCH p.listServiceItems WHERE p.id = :professionalId")
    Optional<Professional> findByIdWithServices(@Param("professionalId") Long professionalId);

}
