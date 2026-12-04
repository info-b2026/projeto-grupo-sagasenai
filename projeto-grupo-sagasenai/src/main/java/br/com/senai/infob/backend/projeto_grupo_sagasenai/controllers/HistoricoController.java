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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Historico;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.Historicoservice;

@RestController 
@RequestMapping ("/historico")
public class HistoricoController {
    @Autowired 
    private Historicoservice historicoService;

    @PostMapping ("/cadastrar")
    public Historico salvar(@org.springframework.web.bind.annotation.RequestBody  Historico historico) {
        return historicoService.salvar(historico);
    }

    @GetMapping("/listar")
    public List<Historico> listar() {
        return historicoService.Listar();
    } 

    @GetMapping ("/buscar-por-id/{id}")
    public  Historico buscarPorId(@PathVariable Integer id) {
        return historicoService.buscarPorId(id);
    }

    @PutMapping ("/atualizar/{id}")
    public Historico atualizar(@PathVariable Integer id, @RequestBody Historico historico) {
        return historicoService.atualizar(id, historico);
    }

    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        historicoService.remover(id);
        return "Historico removido com sucesso!";
    }
}
