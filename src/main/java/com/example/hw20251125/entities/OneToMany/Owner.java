package com.example.hw20251125.entities.OneToMany;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private String passportNumber;
    private LocalDate passportDate;

    @OneToMany(mappedBy = "owner")
    private Set<Car> car = new HashSet<>();
}
