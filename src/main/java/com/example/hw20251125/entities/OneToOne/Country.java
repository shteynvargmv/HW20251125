package com.example.hw20251125.entities.OneToOne;

import com.example.hw20251125.entities.ManyToMany.Language;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToOne
    @JoinColumn(
            name = "capital_id",
            referencedColumnName = "id",
            unique = true
    )
    private Capital capital;

    @ManyToMany
    @JoinTable(
            name = "country_language",
            joinColumns = @JoinColumn(name = "country_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id")
    )
    private Set<Language> language = new HashSet<>();
}
