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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Chamado;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.ChamadoService;

@RestController 
@RequestMapping ("/chamado")
public class ChamadoController {
    @Autowired
    private ChamadoService chamadoService;


   @PostMapping ("/cadastrar")
    public Chamado salvar(@org.springframework.web.bind.annotation.RequestBody Chamado chamado) {
        return chamadoService.salvar(chamado);
    }


    @GetMapping("/listar")
    public List<Chamado> listar() {
        return chamadoService.Listar();
    } 


    @GetMapping ("/buscar-por-id/{id}")
    public  Chamado buscarPorId(@PathVariable Integer id) {
        return chamadoService.buscarPorId(id);
    }


    @PutMapping ("/atualizar/{id}")
    public Chamado atualizar(@PathVariable Integer id, @RequestBody Chamado chamado) {
        return chamadoService.atualizar(id, chamado);
    }


    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        chamadoService.remover(id);
        return "Chamado removido com sucesso!";
    }
}
