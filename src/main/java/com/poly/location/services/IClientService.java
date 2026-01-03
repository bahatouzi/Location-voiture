package com.poly.location.services;

import com.poly.location.entities.Client;

import java.util.List;

public interface IClientService {

    Client saveClient(Client c);

    Client updateClient(Client c);

    void deleteClientById(Long id);

    Client getClient(Long id);

    List<Client> getAllClients();

    List<Client> findByNomContains(String nom);
}
