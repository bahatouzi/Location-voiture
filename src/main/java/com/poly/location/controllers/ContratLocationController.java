package com.poly.location.controllers;

import com.poly.location.entities.ContratLocation;
import com.poly.location.entities.Reservation;
import com.poly.location.services.IContratLocationService;
import com.poly.location.services.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class ContratLocationController {

    private final IContratLocationService contratService;
    private final IReservationService reservationService;

    @GetMapping("/contrats")
    public List<ContratLocation> getAll() {
        return contratService.getAllContrats();
    }

    @GetMapping("/contrats/{id}")
    public ContratLocation getOne(@PathVariable Long id) {
        return contratService.getContrat(id);
    }

    @GetMapping("/contrats/byReservation/{reservationId}")
    public ContratLocation getByReservation(@PathVariable Long reservationId) {
        return contratService.getByReservationId(reservationId);
    }

    @PostMapping("/contrats")
    public ContratLocation createFromReservation(@RequestParam Long reservationId,
                                                 @RequestParam double montantFinal) {
        Reservation reservation = reservationService.getReservation(reservationId);
        if (reservation == null) return null;

        ContratLocation contrat = ContratLocation.builder()
                .dateSignature(LocalDate.now())
                .montantFinal(montantFinal)
                .etatContrat("ACTIF")
                .reservation(reservation)
                .build();

        reservation.setStatut("CONFIRMEE");
        reservationService.updateReservation(reservation);

        return contratService.saveContrat(contrat);
    }

    @PutMapping("/contrats/{id}")
    public ContratLocation update(@PathVariable Long id, @RequestBody ContratLocation contrat) {
        contrat.setId(id);
        return contratService.updateContrat(contrat);
    }

    @DeleteMapping("/contrats/{id}")
    public void delete(@PathVariable Long id) {
        contratService.deleteContratById(id);
    }
}
