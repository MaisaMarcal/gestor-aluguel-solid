package com.tecdes.aluguel.controller;

import java.util.List;

import com.tecdes.aluguel.model.Aluguel;
import com.tecdes.aluguel.repository.AluguelRepository;

public class AluguelController {
        private final AluguelRepository repo;
    
        public AluguelController() {
            this.repo = new AluguelRepository();
        }
    
        public String processarAluguel(Aluguel aluguel) {
            String resultado = aluguel.calcular();
            repo.salvar(resultado);
            return resultado;
        }
    
        public List<String> listarAlugueis() {
            return repo.listar();
        }
    }
    
    
