package com.arcade.vault.controller;

import com.arcade.vault.model.Comandante;
import com.arcade.vault.repository.ComandanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comandanti")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComandanteController {

    private final ComandanteRepository comandanteRepository;

    @GetMapping
    public List<Comandante> getAllComandanti() {
        return comandanteRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Comandante> createComandante(@RequestBody Comandante comandante) {
        Comandante salvato = comandanteRepository.save(comandante);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvato);
    }
}
