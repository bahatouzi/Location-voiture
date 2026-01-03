package com.poly.location.services;

import com.poly.location.entities.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation saveReservation(Reservation r);

    Reservation updateReservation(Reservation r);

    void deleteReservationById(Long id);

    Reservation getReservation(Long id);

    List<Reservation> getAllReservations();

    List<Reservation> findByClientId(Long clientId);

    List<Reservation> findByVehiculeId(Long vehiculeId);

    List<Reservation> findByStatut(String statut);
}

