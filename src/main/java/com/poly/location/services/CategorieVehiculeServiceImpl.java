package com.poly.location.services;

import com.poly.location.entities.CategorieVehicule;
import com.poly.location.repositories.CategorieVehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategorieVehiculeServiceImpl implements ICategorieVehiculeService {

    private final CategorieVehiculeRepository categorieRepository;

    @Override
    public CategorieVehicule saveCategorie(CategorieVehicule c) {
        return categorieRepository.save(c);
    }

    @Override
    public CategorieVehicule updateCategorie(CategorieVehicule c) {
        return categorieRepository.save(c);
    }

    @Override
    public void deleteCategorieById(Long id) {
        categorieRepository.deleteById(id);
    }

    @Override
    public CategorieVehicule getCategorie(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }

    @Override
    public List<CategorieVehicule> getAllCategories() {
        return categorieRepository.findAll();
    }

    @Override
    public List<CategorieVehicule> findByNomContains(String nom) {
        return categorieRepository.findByNomContains(nom);
    }
}
