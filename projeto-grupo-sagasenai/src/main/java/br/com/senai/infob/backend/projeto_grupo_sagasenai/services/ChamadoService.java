package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_grupo_sagasenai.models.Chamado;
import br.com.senai.infob.backend.projeto_grupo_sagasenai.repositories.ChamadoRepository;


@Service
public class ChamadoService {
    @Autowired
    private ChamadoRepository chamadoRepository;


    public Chamado salvar(Chamado chamado){
        return chamadoRepository.save(chamado);
    }


     public List<Chamado> Listar() {
        return chamadoRepository.findAll();
    }


     public Chamado buscarPorId(Integer id) {
        return chamadoRepository.findById(id).get();
    }
   
    public Chamado atualizar(Integer id, Chamado chamado) {
        chamado.setId(id);
        return chamadoRepository.save(chamado);
    }


    public void remover(Integer id) {
        chamadoRepository.deleteById(id);
    }
}


