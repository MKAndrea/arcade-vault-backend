package com.arcade.vault.repository;

import com.arcade.vault.model.Missione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissioneRepository extends JpaRepository<Missione, Long> {
    List<Missione> findByCompletata(Boolean completata);
    List<Missione> findByDifficoltaBoss(String difficoltaBoss);
}
