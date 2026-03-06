package com.example.DemoWorkshop.service;


import com.example.DemoWorkshop.model.Restaurant;
import com.example.DemoWorkshop.repository.RestuarantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RetuarantService {


        private final RestuarantRepository restaurantRepository;

        public RetuarantService(RestuarantRepository restaurantRepository) {
            this.restaurantRepository = restaurantRepository;
        }


        public List<Restaurant> getAllRestuarant() {
            return restaurantRepository.findAll();
        }

        public Restaurant getRestaurantById(long id) {
            return restaurantRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
        }

        public void addRestaurant(Restaurant restaurant) {
            restaurantRepository.save(restaurant);
        }
    public void updateRestaurant(Restaurant restaurant) {
        Restaurant existing = restaurantRepository.findById(restaurant.getId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
        existing.setName(restaurant.getName());
        existing.setLocation(restaurant.getLocation());
        existing.setCuisine(restaurant.getCuisine());
        restaurantRepository.save(existing);
    }

        public void deleteRestuarantById(long id) {
            restaurantRepository.deleteById(id);
        }
    }