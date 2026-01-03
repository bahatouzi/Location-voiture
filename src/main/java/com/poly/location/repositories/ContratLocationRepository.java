package com.poly.location.repositories;

import com.poly.location.entities.ContratLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContratLocationRepository extends JpaRepository<ContratLocation, Long> {

    Optional<ContratLocation> findByReservationId(Long reservationId);
}

