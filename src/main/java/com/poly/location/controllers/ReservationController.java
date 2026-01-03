package com.poly.location.controllers;

import com.poly.location.entities.Reservation;
import com.poly.location.services.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping("/reservations")
    public List<Reservation> getAll() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/reservations/{id}")
    public Reservation getOne(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @GetMapping("/reservations/byClient/{clientId}")
    public List<Reservation> getByClient(@PathVariable Long clientId) {
        return reservationService.findByClientId(clientId);
    }

    @GetMapping("/reservations/byVehicule/{vehiculeId}")
    public List<Reservation> getByVehicule(@PathVariable Long vehiculeId) {
        return reservationService.findByVehiculeId(vehiculeId);
    }

    @PostMapping("/reservations")
    public Reservation add(@RequestBody Reservation reservation) {
        reservation.setStatut("EN_ATTENTE");
        return reservationService.saveReservation(reservation);
    }

    @PutMapping("/reservations/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        reservation.setId(id);
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/reservations/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.deleteReservationById(id);
    }
}
