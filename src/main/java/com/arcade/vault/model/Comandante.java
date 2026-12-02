package com.arcade.vault.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comandanti")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comandante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String ruolo;

    @Column(nullable = false)
    private Integer livello;

    @Column(nullable = false, length = 100)
    private String roccaforte;
}
