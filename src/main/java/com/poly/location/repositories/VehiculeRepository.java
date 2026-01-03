package com.poly.location.repositories;

import com.poly.location.entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByModeleContains(String modele);

    List<Vehicule> findByEtat(String etat);

    List<Vehicule> findByCategorieId(Long idCategorie);
}
