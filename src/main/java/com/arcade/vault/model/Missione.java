package com.arcade.vault.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "missioni")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Missione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titolo;

    @Column(nullable = false, length = 100)
    private String regione;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descrizione;

    @Column(nullable = false)
    private Integer gradoPericolo; // da 1 a 5

    @Column(nullable = false)
    private Integer ricompensaOro;

    @Builder.Default
    @Column(nullable = false)
    private Boolean completata = false;

    @Builder.Default
    @Column(nullable = false)
    private Boolean prioritaAlta = false;

    private LocalDate dataAssegnazione;

    @Column(nullable = false)
    private Integer tempoStimatoGiorni;

    @Column(nullable = false, length = 30)
    private String difficoltaBoss; // 'Normale', 'Eroico', 'Mitico'

    @Builder.Default
    @Column(nullable = false)
    private Boolean assegnata = false;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "missione_squadra", joinColumns = @JoinColumn(name = "missione_id"))
    @Column(name = "membro")
    @Builder.Default
    private List<String> squadraAssegnata = new ArrayList<>();

    @Column(nullable = false, length = 100)
    private String mandante;
}
