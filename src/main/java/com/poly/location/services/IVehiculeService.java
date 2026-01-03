package com.poly.location.services;

import com.poly.location.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule saveVehicule(Vehicule v);

    Vehicule updateVehicule(Vehicule v);

    void deleteVehiculeById(Long id);

    Vehicule getVehicule(Long id);

    List<Vehicule> getAllVehicules();

    List<Vehicule> findByModeleContains(String modele);

    List<Vehicule> findByEtat(String etat);

    List<Vehicule> findByCategorieId(Long idCategorie);
}
