package br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    
}
