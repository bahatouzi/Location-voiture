package com.poly.location.services;

import com.poly.location.entities.ContratLocation;

import java.util.List;

public interface IContratLocationService {

    ContratLocation saveContrat(ContratLocation c);

    ContratLocation updateContrat(ContratLocation c);

    void deleteContratById(Long id);

    ContratLocation getContrat(Long id);

    List<ContratLocation> getAllContrats();

    ContratLocation getByReservationId(Long reservationId);
}
