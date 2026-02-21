package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DanisanRepository extends JpaRepository<Danisan, Long> {
    Optional<Danisan> findByEmail(String email);
    boolean existsByEmail(String email);
}
