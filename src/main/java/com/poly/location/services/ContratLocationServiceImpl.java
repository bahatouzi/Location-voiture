package com.poly.location.services;

import com.poly.location.entities.ContratLocation;
import com.poly.location.repositories.ContratLocationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ContratLocationServiceImpl implements IContratLocationService {

    private final ContratLocationRepository contratRepository;

    @Override
    public ContratLocation saveContrat(ContratLocation c) {
        return contratRepository.save(c);
    }

    @Override
    public ContratLocation updateContrat(ContratLocation c) {
        return contratRepository.save(c);
    }

    @Override
    public void deleteContratById(Long id) {
        contratRepository.deleteById(id);
    }

    @Override
    public ContratLocation getContrat(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

    @Override
    public List<ContratLocation> getAllContrats() {
        return contratRepository.findAll();
    }

    @Override
    public ContratLocation getByReservationId(Long reservationId) {
        return contratRepository.findByReservationId(reservationId).orElse(null);
    }
}
