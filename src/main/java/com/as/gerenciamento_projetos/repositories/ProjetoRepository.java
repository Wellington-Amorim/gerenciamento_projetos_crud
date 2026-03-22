package com.as.gerenciamento_projetos.repositories;

import com.as.gerenciamento_projetos.models.ProjetoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<ProjetoModel, Long> {
}
