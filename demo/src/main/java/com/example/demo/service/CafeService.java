package com.example.demo.service;

import com.example.demo.model.Cafe;
import com.example.demo.model.User;

import java.util.List;
import java.util.Optional;

public interface CafeService {
    Cafe createCafe(Cafe cafe, User owner);
    Optional<Cafe> getCafeById(Long id);
    List<Cafe> getAllCafes();
    List<Cafe> getCafesByOwner(User owner);
    Cafe updateCafe(Cafe cafe);
}
