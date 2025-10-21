package com.fiap.spring_api.service;

import com.fiap.spring_api.dto.PerfilRequestDTO;
import com.fiap.spring_api.dto.PerfilResponseDTO;
import com.fiap.spring_api.model.PerfilDeInvestidor;
import com.fiap.spring_api.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service // Anotação que define esta classe como um componente de serviço
public class PerfilService {

  @Autowired
  private PerfilRepository perfilRepository;

  // Método para criar um novo perfil
  public PerfilResponseDTO criarPerfil(PerfilRequestDTO requestDTO) {
    PerfilDeInvestidor novoPerfil = new PerfilDeInvestidor();
    novoPerfil.setUsuarioId(requestDTO.usuarioId());
    novoPerfil.setNivelDeRisco(requestDTO.nivelDeRisco());

    PerfilDeInvestidor perfilSalvo = perfilRepository.save(novoPerfil);
    return new PerfilResponseDTO(perfilSalvo.getId(), perfilSalvo.getUsuarioId(), perfilSalvo.getNivelDeRisco());
  }

  // Método para listar todos os perfis
  public List<PerfilResponseDTO> listarTodos() {
    return perfilRepository.findAll()
      .stream()
      .map(perfil -> new PerfilResponseDTO(perfil.getId(), perfil.getUsuarioId(), perfil.getNivelDeRisco()))
      .collect(Collectors.toList());
  }

  // Método para buscar um perfil por ID
  public Optional<PerfilResponseDTO> buscarPorId(Long id) {
    return perfilRepository.findById(id)
      .map(perfil -> new PerfilResponseDTO(perfil.getId(), perfil.getUsuarioId(), perfil.getNivelDeRisco()));
  }

  // Método para atualizar um perfil
  public Optional<PerfilResponseDTO> atualizarPerfil(Long id, PerfilRequestDTO requestDTO) {
    return perfilRepository.findById(id)
      .map(perfilExistente -> {
        perfilExistente.setUsuarioId(requestDTO.usuarioId());
        perfilExistente.setNivelDeRisco(requestDTO.nivelDeRisco());
        PerfilDeInvestidor perfilAtualizado = perfilRepository.save(perfilExistente);
        return new PerfilResponseDTO(perfilAtualizado.getId(), perfilAtualizado.getUsuarioId(), perfilAtualizado.getNivelDeRisco());
      });
  }

  // Método para deletar um perfil
  public boolean deletarPerfil(Long id) {
    if (perfilRepository.existsById(id)) {
      perfilRepository.deleteById(id);
      return true;
    }
    return false;
  }
}
