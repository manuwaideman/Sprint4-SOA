package com.fiap.spring_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "perfis_investidor")
@Data
public class PerfilDeInvestidor {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "usuario_id", nullable = false)
  private Long usuarioId;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private NivelRisco nivelDeRisco;

  // Construtor vazio (JPA precisa)
  public PerfilDeInvestidor() {
  }
}
