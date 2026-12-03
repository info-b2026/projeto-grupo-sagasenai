package br.com.senai.infob.backend.projeto_grupo_sagasenai.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class ContratoService {
    @Autowired 
    private ContratoRepository contratoRepository;

    public Contrato salvar(Contrato contrato){
        return contratoRepository.save(contrato);
    }

     public List<Contrato> Listar() {
        return contratoRepository.findAll();
    }

     public Contrato buscarPorId(Integer id) {
        return contratoRepository.findById(id).get();
    }
    
    public Contrato atualizar(Integer id, Contrato contrato) {
        contrato.setId(id);
        return contratoRepository.save(contrato);
    }

    public void remover(Integer id) {
        contratoRepository.deleteById(id);
    }
}
