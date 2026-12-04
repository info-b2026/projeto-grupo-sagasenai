package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Analise;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.AnaliseRepository;

@Service 
public class AnaliseService {
    @Autowired
    private AnaliseRepository analiseRepository;


    public Analise salvar(Analise analise){
        return analiseRepository.save(analise);
    }


     public List<Analise> Listar() {
        return analiseRepository.findAll();
    }


     public Analise buscarPorId(Integer id) {
        return analiseRepository.findById(id).get();
    }
   
    public Analise atualizar(Integer id, Analise analise) {
        analise.setId(id);
        return analiseRepository.save(analise);
    }


    public void remover(Integer id) {
        analiseRepository.deleteById(id);
    }
}
