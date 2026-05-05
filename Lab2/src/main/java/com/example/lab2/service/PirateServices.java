package com.example.lab2.service;

import com.example.lab2.domain.entity.Pirate;

import java.util.List;
import java.util.UUID;

public interface PirateServices {
    void createPirate(Pirate pirate);
    List<Pirate> getAllPirates();
    Pirate getPirate(UUID id);
    void updatePirate(UUID id, Pirate pirate);
    Pirate deletePirate(UUID id);
}
