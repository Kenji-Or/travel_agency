package com.dev.evaluation.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "airplane")
public class Plane {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "name")
    private String name;
}
