package com.arcade.vault.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cacciatori")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cacciatore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 120)
    private String email;

    @Embedded
    @Builder.Default
    private Address address = new Address();

    @Embedded
    @Builder.Default
    private Company company = new Company();

    @Column(nullable = false)
    @Builder.Default
    private Integer rango = 3;

    @Builder.Default
    @Column(nullable = false)
    private Boolean arruolato = false;

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Address {
        @Column(name = "city", length = 100)
        private String city;
    }

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Company {
        @Column(name = "company_name", length = 100)
        private String name;
    }
}
