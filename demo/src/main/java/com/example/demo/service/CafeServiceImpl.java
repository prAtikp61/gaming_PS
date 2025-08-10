package com.example.demo.service;

import com.example.demo.model.Cafe;
import com.example.demo.model.User;
import com.example.demo.repository.CafeRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CafeServiceImpl implements CafeService {

    private final CafeRepository cafeRepository;
    private final UserRepository userRepository;

    public CafeServiceImpl(CafeRepository cafeRepository, UserRepository userRepository) {
        this.cafeRepository = cafeRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Cafe createCafe(Cafe cafe, User owner) {
        cafe.setOwner(owner);
        return cafeRepository.save(cafe);
    }

    @Override
    public Optional<Cafe> getCafeById(Long id) {
        return cafeRepository.findById(id);
    }

    @Override
    public List<Cafe> getAllCafes() {
        return cafeRepository.findAll();
    }

    @Override
    public List<Cafe> getCafesByOwner(User owner) {
        return cafeRepository.findAll().stream()
                .filter(cafe -> cafe.getOwner().getId().equals(owner.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public Cafe updateCafe(Cafe cafe) {
        return cafeRepository.save(cafe);
    }
}
