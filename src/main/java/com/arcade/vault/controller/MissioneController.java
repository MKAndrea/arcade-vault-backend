package com.arcade.vault.controller;

import com.arcade.vault.model.Missione;
import com.arcade.vault.repository.MissioneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/missioni")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MissioneController {

    private final MissioneRepository missioneRepository;

    @GetMapping
    public List<Missione> getAllMissioni() {
        return missioneRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Missione> getMissioneById(@PathVariable Long id) {
        return missioneRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Missione> createMissione(@RequestBody Missione missione) {
        if (missione.getDataAssegnazione() == null) {
            missione.setDataAssegnazione(LocalDate.now());
        }
        if (missione.getCompletata() == null) {
            missione.setCompletata(false);
        }
        if (missione.getAssegnata() == null) {
            missione.setAssegnata(false);
        }
        if (missione.getSquadraAssegnata() == null) {
            missione.setSquadraAssegnata(new ArrayList<>());
        }
        Missione salvata = missioneRepository.save(missione);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvata);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Missione> updateMissione(@PathVariable Long id, @RequestBody Missione aggiornata) {
        return missioneRepository.findById(id).map(m -> {
            m.setTitolo(aggiornata.getTitolo());
            m.setRegione(aggiornata.getRegione());
            m.setDescrizione(aggiornata.getDescrizione());
            m.setGradoPericolo(aggiornata.getGradoPericolo());
            m.setRicompensaOro(aggiornata.getRicompensaOro());
            m.setCompletata(aggiornata.getCompletata());
            m.setPrioritaAlta(aggiornata.getPrioritaAlta());
            m.setTempoStimatoGiorni(aggiornata.getTempoStimatoGiorni());
            m.setDifficoltaBoss(aggiornata.getDifficoltaBoss());
            m.setAssegnata(aggiornata.getAssegnata());
            if (aggiornata.getSquadraAssegnata() != null) {
                m.setSquadraAssegnata(aggiornata.getSquadraAssegnata());
            }
            m.setMandante(aggiornata.getMandante());
            return ResponseEntity.ok(missioneRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/toggle-completata")
    public ResponseEntity<Missione> toggleCompletata(@PathVariable Long id) {
        return missioneRepository.findById(id).map(m -> {
            m.setCompletata(!Boolean.TRUE.equals(m.getCompletata()));
            return ResponseEntity.ok(missioneRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/assegna")
    public ResponseEntity<Missione> assegnaSquadra(@PathVariable Long id, @RequestBody Map<String, List<String>> payload) {
        List<String> squadra = payload.get("squadra");
        return missioneRepository.findById(id).map(m -> {
            m.setAssegnata(true);
            m.setSquadraAssegnata(squadra != null ? squadra : new ArrayList<>());
            return ResponseEntity.ok(missioneRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/rilascia")
    public ResponseEntity<Missione> rilasciaMissione(@PathVariable Long id) {
        return missioneRepository.findById(id).map(m -> {
            m.setAssegnata(false);
            m.getSquadraAssegnata().clear();
            return ResponseEntity.ok(missioneRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMissione(@PathVariable Long id) {
        if (!missioneRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        missioneRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
