package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Historico;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.HistoricoRepository;

@Service 
public class Historicoservice {
    @Autowired 
    private HistoricoRepository historicoRepository;

    public Historico salvar(Historico historico){
        return historicoRepository.save(historico);
    }

     public List<Historico> Listar() {
        return historicoRepository.findAll();
    }

     public Historico buscarPorId(Integer id) {
        return historicoRepository.findById(id).get();
    }
    
    public Historico atualizar(Integer id, Historico historico) {
        historico.setId(id);
        return historicoRepository.save(historico);
    }

    public void remover(Integer id) {
        historicoRepository.deleteById(id);
    }
}
