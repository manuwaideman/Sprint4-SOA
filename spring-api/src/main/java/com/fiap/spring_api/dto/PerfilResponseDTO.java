package com.fiap.spring_api.dto;

import com.fiap.spring_api.model.NivelRisco;

public record PerfilResponseDTO(
  Long id,
  Long usuarioId,
  NivelRisco nivelDeRisco
) {
}
