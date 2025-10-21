package com.fiap.spring_api.controller;

import com.fiap.spring_api.dto.PerfilRequestDTO;
import com.fiap.spring_api.dto.PerfilResponseDTO;
import com.fiap.spring_api.service.PerfilService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfis") // ✅ padronizado com /api prefix
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PerfilResponseDTO criarPerfil(@Valid @RequestBody PerfilRequestDTO requestDTO) {
        return perfilService.criarPerfil(requestDTO);
    }

    @GetMapping
    public List<PerfilResponseDTO> listarTodos() {
        return perfilService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerfilResponseDTO> buscarPorId(@PathVariable Long id) {
        return perfilService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilResponseDTO> atualizarPerfil(@PathVariable Long id,
                                                             @Valid @RequestBody PerfilRequestDTO requestDTO) {
        return perfilService.atualizarPerfil(id, requestDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPerfil(@PathVariable Long id) {
        if (perfilService.deletarPerfil(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
