package com.poly.location.controllers;

import com.poly.location.entities.CategorieVehicule;
import com.poly.location.services.ICategorieVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class CategorieVehiculeController {

    private final ICategorieVehiculeService categorieService;

    @GetMapping("/categories")
    public List<CategorieVehicule> getAll() {
        return categorieService.getAllCategories();
    }

    @GetMapping("/categories/{id}")
    public CategorieVehicule getOne(@PathVariable Long id) {
        return categorieService.getCategorie(id);
    }

    @GetMapping("/categories/byNom")
    public List<CategorieVehicule> getByNom(@RequestParam String nom) {
        return categorieService.findByNomContains(nom);
    }

    @PostMapping("/categories")
    public CategorieVehicule add(@RequestBody CategorieVehicule categorie) {
        return categorieService.saveCategorie(categorie);
    }

    @PutMapping("/categories/{id}")
    public CategorieVehicule update(@PathVariable Long id, @RequestBody CategorieVehicule categorie) {
        categorie.setId(id);
        return categorieService.updateCategorie(categorie);
    }

    @DeleteMapping("/categories/{id}")
    public void delete(@PathVariable Long id) {
        categorieService.deleteCategorieById(id);
    }
}
