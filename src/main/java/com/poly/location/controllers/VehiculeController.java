package com.poly.location.controllers;

import com.poly.location.entities.Vehicule;
import com.poly.location.services.IVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping("/vehicules")
    public List<Vehicule> getAll() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/vehicules/{id}")
    public Vehicule getOne(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @GetMapping("/vehicules/byModele")
    public List<Vehicule> getByModele(@RequestParam String modele) {
        return vehiculeService.findByModeleContains(modele);
    }

    @GetMapping("/vehicules/byEtat")
    public List<Vehicule> getByEtat(@RequestParam String etat) {
        return vehiculeService.findByEtat(etat);
    }

    @GetMapping("/vehicules/byCategorie/{idCat}")
    public List<Vehicule> getByCategorie(@PathVariable Long idCat) {
        return vehiculeService.findByCategorieId(idCat);
    }

    @PostMapping("/vehicules")
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return vehiculeService.saveVehicule(vehicule);
    }

    @PutMapping("/vehicules/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        vehicule.setId(id);
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/vehicules/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.deleteVehiculeById(id);
    }
}

