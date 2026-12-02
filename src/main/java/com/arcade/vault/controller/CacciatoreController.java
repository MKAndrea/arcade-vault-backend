package com.arcade.vault.controller;

import com.arcade.vault.model.Cacciatore;
import com.arcade.vault.repository.CacciatoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cacciatori")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CacciatoreController {

    private final CacciatoreRepository cacciatoreRepository;

    @GetMapping
    public List<Cacciatore> getAllCacciatori(@RequestParam(required = false) Boolean arruolato) {
        if (arruolato != null) {
            return cacciatoreRepository.findByArruolato(arruolato);
        }
        return cacciatoreRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cacciatore> getCacciatoreById(@PathVariable Long id) {
        return cacciatoreRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cacciatore> createCacciatore(@RequestBody Cacciatore cacciatore) {
        if (cacciatore.getRango() == null) {
            cacciatore.setRango(3);
        }
        if (cacciatore.getArruolato() == null) {
            cacciatore.setArruolato(false);
        }
        Cacciatore salvato = cacciatoreRepository.save(cacciatore);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvato);
    }

    @PatchMapping("/{id}/arruola")
    public ResponseEntity<Cacciatore> arruolaCacciatore(@PathVariable Long id) {
        return cacciatoreRepository.findById(id).map(c -> {
            c.setArruolato(true);
            return ResponseEntity.ok(cacciatoreRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/congeda")
    public ResponseEntity<Cacciatore> congedaCacciatore(@PathVariable Long id) {
        return cacciatoreRepository.findById(id).map(c -> {
            c.setArruolato(false);
            return ResponseEntity.ok(cacciatoreRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCacciatore(@PathVariable Long id) {
        if (!cacciatoreRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        cacciatoreRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
