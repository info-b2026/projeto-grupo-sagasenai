package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Documento;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.DocumentoRepository;

@Service 
public class DocumentoService {
    @Autowired 
    private DocumentoRepository documentoRepository;

    public Documento salvar(Documento documento){
        return documentoRepository.save(documento);
    }

     public List<Documento> Listar() {
        return documentoRepository.findAll();
    }

     public Documento buscarPorId(Integer id) {
        return documentoRepository.findById(id).get();
    }
    
    public Documento atualizar(Integer id, Documento documento) {
        documento.setId(id);
        return documentoRepository.save(documento);
    }

    public void remover(Integer id) {
        documentoRepository.deleteById(id);
    }
}