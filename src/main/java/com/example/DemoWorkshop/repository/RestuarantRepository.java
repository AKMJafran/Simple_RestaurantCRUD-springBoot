package com.example.DemoWorkshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.DemoWorkshop.model.Restaurant;
import org.springframework.stereotype.Component;

@Component
public interface RestuarantRepository extends JpaRepository<Restaurant, Long> {
}
