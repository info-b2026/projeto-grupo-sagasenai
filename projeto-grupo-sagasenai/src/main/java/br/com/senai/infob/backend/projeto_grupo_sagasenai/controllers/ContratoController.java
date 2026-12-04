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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Contrato;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.ContratoService;


@RestController
@RequestMapping ("/contrato")
public class ContratoController {
    @Autowired
    private ContratoService contratoService;


   @PostMapping ("/cadastrar")
    public Contrato salvar(@org.springframework.web.bind.annotation.RequestBody  Contrato contrato) {
        return contratoService.salvar(contrato);
    }


    @GetMapping("/listar")
    public List<Contrato> listar() {
        return contratoService.Listar();
    } 


    @GetMapping ("/buscar-por-id/{id}")
    public  Contrato buscarPorId(@PathVariable Integer id) {
        return contratoService.buscarPorId(id);
    }


    @PutMapping ("/atualizar/{id}")
    public Contrato atualizar(@PathVariable Integer id, @RequestBody Contrato contrato) {
        return contratoService.atualizar(id, contrato);
    }


    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        contratoService.remover(id);
        return "Contrato removido com sucesso!";
    }
}
