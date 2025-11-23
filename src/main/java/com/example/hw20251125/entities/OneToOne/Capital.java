package com.example.hw20251125.entities.OneToOne;

import jakarta.persistence.*;

@Entity
public class Capital {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Long population;

    @OneToOne(mappedBy = "capital")
    private Country country;
}