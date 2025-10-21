package com.fiap.spring_api.exception;

import com.fiap.spring_api.dto.ErroDeValidacaoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice // Anotação que torna esta classe um handler de exceções global
public class RestExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class) // Este metodo tratará exceções de validação
  @ResponseStatus(HttpStatus.BAD_REQUEST) // Define o status HTTP da resposta para 400
  public List<ErroDeValidacaoDTO> handleValidationExceptions(MethodArgumentNotValidException ex) {
    // Pega todos os erros de validação da exceção
    return ex.getBindingResult().getFieldErrors().stream()
      // Para cada erro, cria nosso DTO de erro personalizado
      .map(error -> new ErroDeValidacaoDTO(error.getField(), error.getDefaultMessage()))
      // Coleta todos os DTOs em uma lista
      .collect(Collectors.toList());
  }
}
