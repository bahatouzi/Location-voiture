package com.poly.location.services;

import com.poly.location.entities.CategorieVehicule;

import java.util.List;

public interface ICategorieVehiculeService {

    CategorieVehicule saveCategorie(CategorieVehicule c);

    CategorieVehicule updateCategorie(CategorieVehicule c);

    void deleteCategorieById(Long id);

    CategorieVehicule getCategorie(Long id);

    List<CategorieVehicule> getAllCategories();

    List<CategorieVehicule> findByNomContains(String nom);
}
