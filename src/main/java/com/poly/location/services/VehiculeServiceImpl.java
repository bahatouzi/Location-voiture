package com.poly.location.services;

import com.poly.location.entities.Vehicule;
import com.poly.location.repositories.VehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;

    @Override
    public Vehicule saveVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void deleteVehiculeById(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public List<Vehicule> findByModeleContains(String modele) {
        return vehiculeRepository.findByModeleContains(modele);
    }

    @Override
    public List<Vehicule> findByEtat(String etat) {
        return vehiculeRepository.findByEtat(etat);
    }

    @Override
    public List<Vehicule> findByCategorieId(Long idCategorie) {
        return vehiculeRepository.findByCategorieId(idCategorie);
    }
}
