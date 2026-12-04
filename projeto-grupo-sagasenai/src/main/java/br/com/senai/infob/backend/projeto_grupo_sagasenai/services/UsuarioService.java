package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Usuario;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.UsuarioRepository;

@Service 
public class UsuarioService {
    @Autowired 
    private UsuarioRepository usuarioRepository;

    public Usuario salvar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

     public List<Usuario> Listar() {
        return usuarioRepository.findAll();
    }

     public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).get();
    }
    
    public Usuario atualizar(Integer id, Usuario usuario) {
        usuario.setId(id);
        return usuarioRepository.save(usuario);
    }

    public void remover(Integer id) {
        usuarioRepository.deleteById(id);
    }
}