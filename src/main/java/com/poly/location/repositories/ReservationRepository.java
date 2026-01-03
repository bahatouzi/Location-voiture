package com.poly.location.repositories;

import com.poly.location.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClientId(Long clientId);

    List<Reservation> findByVehiculeId(Long vehiculeId);

    List<Reservation> findByStatut(String statut);
}
