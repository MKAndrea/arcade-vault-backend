package com.arcade.vault.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Party {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nomeParty;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "party_membri", joinColumns = @JoinColumn(name = "party_id"))
    @Column(name = "membro")
    @Builder.Default
    private List<String> membri = new ArrayList<>();

    @Column(nullable = false)
    private Integer rangoMedio;

    @Column(nullable = false)
    private Integer rangoMax;

    @Builder.Default
    private LocalDate dataCreazione = LocalDate.now();
}
