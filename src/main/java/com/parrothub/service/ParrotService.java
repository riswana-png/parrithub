package com.parrothub.service;

import com.parrothub.entity.Parrot;
import com.parrothub.repository.ParrotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParrotService {

    @Autowired
    private ParrotRepository parrotRepo;

    public Parrot saveParrot(Parrot parrot) {
        return parrotRepo.save(parrot);
    }

    public List<Parrot> getAllParrots() {
        return parrotRepo.findAll();
    }

    public Parrot getParrotById(Long id) {
        return parrotRepo.findById(id).orElse(null);
    }

    public void deleteParrot(Long id) {
        parrotRepo.deleteById(id);
    }

    public List<Parrot> getParrotsBySeller(Long sellerId) {
        return parrotRepo.findBySellerId(sellerId);
    }

    public List<Parrot> getParrotsBySpecies(String species) {
        return parrotRepo.findBySpecies(species);
    }
}
