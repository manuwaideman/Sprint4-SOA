package com.fiap.spring_api.dto;

import com.fiap.spring_api.model.NivelRisco;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Este é o DTO (Data Transfer Object) que a sua API recebe ao criar ou atualizar um perfil.
// Adicionamos as anotações de validação diretamente nos campos.
public record PerfilRequestDTO(

  // Esta anotação garante que o campo 'usuarioId' não pode ser nulo na requisição.
  // A mensagem é o texto de erro que será retornado se a regra for violada.
  @NotNull(message = "O ID do usuário não pode ser nulo.")
  @Positive(message = "O ID do usuário deve ser um número positivo.")
  Long usuarioId,

  // Esta anotação garante que o 'nivelDeRisco' não pode ser nulo.
  @NotNull(message = "O nível de risco não pode ser nulo.")
  NivelRisco nivelDeRisco
) {
}
