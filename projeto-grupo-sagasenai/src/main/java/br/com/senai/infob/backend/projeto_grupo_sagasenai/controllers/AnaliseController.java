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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Analise;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.AnaliseService;

@RestController 
@RequestMapping ("/analise")
public class AnaliseController {
    @Autowired
    private AnaliseService analiseService;


   @PostMapping ("/cadastrar")
    public Analise salvar(@org.springframework.web.bind.annotation.RequestBody Analise analise) {
        return analiseService.salvar(analise);
    }


    @GetMapping("/listar")
    public List<Analise> listar() {
        return analiseService.Listar();
    } 


    @GetMapping ("/buscar-por-id/{id}")
    public  Analise buscarPorId(@PathVariable Integer id) {
        return analiseService.buscarPorId(id);
    }


    @PutMapping ("/atualizar/{id}")
    public Analise atualizar(@PathVariable Integer id, @RequestBody Analise analise) {
        return analiseService.atualizar(id, analise);
    }


    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        analiseService.remover(id);
        return "Analise removida com sucesso!";
    }
}
