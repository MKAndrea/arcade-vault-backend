package com.arcade.vault.controller;

import com.arcade.vault.model.Party;
import com.arcade.vault.repository.PartyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/parties")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PartyController {

    private final PartyRepository partyRepository;

    @GetMapping
    public List<Party> getAllParties() {
        return partyRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Party> createParty(@RequestBody Party party) {
        if (party.getDataCreazione() == null) {
            party.setDataCreazione(LocalDate.now());
        }
        Party salvato = partyRepository.save(party);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvato);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParty(@PathVariable Long id) {
        if (!partyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        partyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
