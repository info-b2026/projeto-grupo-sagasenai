package br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
    
}
