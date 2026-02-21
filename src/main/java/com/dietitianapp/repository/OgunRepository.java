package com.dietitianapp.repository;

import com.dietitianapp.domain.Ogun;
import com.dietitianapp.domain.Ogun.OgunTipi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OgunRepository extends JpaRepository<Ogun, Long> {
    List<Ogun> findByOgunTipi(OgunTipi ogunTipi);
    List<Ogun> findByAdContainingIgnoreCase(String ad);
}
