package br.com.senai.infob.backend.projeto_grupo_sagasenai.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Usuario;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.UsuarioService;


@RestController
@RequestMapping ("/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;


    @PostMapping ("/cadastrar")
    public Usuario salvar(@org.springframework.web.bind.annotation.RequestBody  Usuario usuario) {
        return usuarioService.salvar(usuario);
    }


    @GetMapping("/listar")
    public List<Usuario> listar() {
        return usuarioService.Listar();
    }


    @GetMapping ("/buscar-por-id/{id}")
    public  Usuario buscarPorId(@PathVariable Integer id) {
        return usuarioService.buscarPorId(id);
    }


    @PutMapping ("/atualizar/{id}")
    public Usuario atualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        return usuarioService.atualizar(id, usuario);
    }


    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        usuarioService.remover(id);
        return "Usuário removido com sucesso!";
    }
}
