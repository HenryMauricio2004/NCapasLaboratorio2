package com.example.lab2.service.impl;

import com.example.lab2.domain.entity.Pirate;
import com.example.lab2.repository.PirateRepository;
import com.example.lab2.service.PirateServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateServices {

    private final PirateRepository pirateRepository;

    @Override
    public void createPirate(Pirate pirate) {
        pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }

    @Override
    public Pirate getPirate(UUID id) {
        return pirateRepository.getPirateById(id);
    }

    @Override
    public void updatePirate(UUID id, Pirate pirate) {
        Pirate existPirate = pirateRepository.getPirateById(id);

        existPirate.setName(pirate.getName());
        existPirate.setBounty(pirate.getBounty());
        existPirate.setCrew(pirate.getCrew());
        existPirate.setIsAlive(pirate.getIsAlive());

        pirateRepository.save(existPirate);
    }

    @Override
    public Pirate deletePirate(UUID id) {
        Pirate existPirate = pirateRepository.getPirateById(id);
        pirateRepository.deleteById(id);
        return existPirate;
    }

}
