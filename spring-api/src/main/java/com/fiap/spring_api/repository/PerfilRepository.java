package com.fiap.spring_api.repository;

import com.fiap.spring_api.model.PerfilDeInvestidor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Indica ao Spring que esta é uma interface de repositório
public interface PerfilRepository extends JpaRepository<PerfilDeInvestidor, Long> {
  // A mágica do Spring Data JPA acontece aqui!
  // Não precisamos escrever nenhum método por enquanto.
}
