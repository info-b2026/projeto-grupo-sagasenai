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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Pendencia;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.PendenciaService;

@RestController 
@RequestMapping ("/pendencia")
public class PendenciaController {
    @Autowired
    private PendenciaService pendenciaService;


    @PostMapping ("/cadastrar")
    public Pendencia salvar(@org.springframework.web.bind.annotation.RequestBody  Pendencia pendencia) {
        return pendenciaService.salvar(pendencia);
    }


    @GetMapping("/listar")
    public List<Pendencia> listar() {
        return pendenciaService.Listar();
    }


    @GetMapping ("/buscar-por-id/{id}")
    public  Pendencia buscarPorId(@PathVariable Integer id) {
        return pendenciaService.buscarPorId(id);
    }


    @PutMapping ("/atualizar/{id}")
    public Pendencia atualizar(@PathVariable Integer id, @RequestBody Pendencia pendencia) {
        return pendenciaService.atualizar(id, pendencia);
    }


    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        pendenciaService.remover(id);
        return "Pendência removida com sucesso!";
    }
}
