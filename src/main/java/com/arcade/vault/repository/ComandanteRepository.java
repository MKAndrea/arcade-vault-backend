package com.arcade.vault.repository;

import com.arcade.vault.model.Comandante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComandanteRepository extends JpaRepository<Comandante, Long> {
    Optional<Comandante> findByNome(String nome);
}
