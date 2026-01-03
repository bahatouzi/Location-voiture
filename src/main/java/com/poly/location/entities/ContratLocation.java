package com.poly.location.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "contrats_location")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContratLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateSignature;
    private Double montantFinal;
    private String etatContrat;    // ACTIF, CLOTURE, ANNULE

    @OneToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;
}
