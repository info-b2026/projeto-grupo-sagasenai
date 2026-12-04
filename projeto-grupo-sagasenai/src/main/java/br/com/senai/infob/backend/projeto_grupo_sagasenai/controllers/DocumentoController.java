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

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Documento;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.services.DocumentoService;

@RestController 
@RequestMapping ("/documento")
public class DocumentoController {
    @Autowired 
    private DocumentoService documentoService;

    @PostMapping ("/cadastrar")
    public Documento salvar(@org.springframework.web.bind.annotation.RequestBody  Documento documento) {
        return documentoService.salvar(documento);
    }

    @GetMapping("/listar")
    public List<Documento> listar() {
        return documentoService.Listar();
    } 

    @GetMapping ("/buscar-por-id/{id}")
    public  Documento buscarPorId(@PathVariable Integer id) {
        return documentoService.buscarPorId(id);
    }

    @PutMapping ("/atualizar/{id}")
    public Documento atualizar(@PathVariable Integer id, @RequestBody Documento documento) {
        return documentoService.atualizar(id, documento);
    }

    @DeleteMapping ("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        documentoService.remover(id);
        return "Documento removido com sucesso!";
    }
}
