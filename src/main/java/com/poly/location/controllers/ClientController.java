package com.poly.location.controllers;

import com.poly.location.entities.Client;
import com.poly.location.services.IClientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @GetMapping("/clients")
    public List<Client> getAll() {
        return clientService.getAllClients();
    }

    @GetMapping("/clients/{id}")
    public Client getOne(@PathVariable Long id) {
        return clientService.getClient(id);
    }

    @GetMapping("/clients/byNom")
    public List<Client> getByNom(@RequestParam String nom) {
        return clientService.findByNomContains(nom);
    }

    @PostMapping("/clients")
    public Client addClient(@RequestBody Client client) {
        return clientService.saveClient(client);
    }

    @PutMapping("/clients/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client client) {
        client.setId(id);
        return clientService.updateClient(client);
    }

    @DeleteMapping("/clients/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClientById(id);
    }
}
