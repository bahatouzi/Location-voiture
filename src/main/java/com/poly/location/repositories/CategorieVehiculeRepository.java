package com.poly.location.repositories;

import com.poly.location.entities.CategorieVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategorieVehiculeRepository extends JpaRepository<CategorieVehicule, Long> {

    List<CategorieVehicule> findByNomContains(String keyword);
}
