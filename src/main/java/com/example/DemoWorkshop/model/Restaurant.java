package com.example.DemoWorkshop.model;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "restaurant")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Restaurant {
@Id
    private long id;
    private String name;
    private String location;
    private Double rating;
    private String cuisine;
}
