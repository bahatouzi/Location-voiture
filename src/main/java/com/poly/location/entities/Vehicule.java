package com.poly.location.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vehicules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricule;
    private String modele;
    private Double kilometrage;
    private String etat; // ex: DISPONIBLE, EN_LOCATION, EN_MAINTENANCE

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private CategorieVehicule categorie;
}
