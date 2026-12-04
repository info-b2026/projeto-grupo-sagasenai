package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Pendencia;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.PendenciaRepository;

@Service 
public class PendenciaService {
    @Autowired 
    private PendenciaRepository pendenciaRepository;

    public Pendencia salvar(Pendencia pendencia){
        return pendenciaRepository.save(pendencia);
    }

     public List<Pendencia> Listar() {
        return pendenciaRepository.findAll();
    }

     public Pendencia buscarPorId(Integer id) {
        return pendenciaRepository.findById(id).get();
    }
    
    public Pendencia atualizar(Integer id, Pendencia pendencia) {
        pendencia.setId(id);
        return pendenciaRepository.save(pendencia);
    }

    public void remover(Integer id) {
        pendenciaRepository.deleteById(id);
    }
}
