package com.tecdes.aluguel.controller;

import com.tecdes.aluguel.model.Aluguel;
import com.tecdes.aluguel.repository.AluguelRepository;

public class AluguelController {
    private final AluguelRepository repo = new AluguelRepository();

    public void processarAluguel(Aluguel aluguel) {
        String resultado = aluguel.calcular();
        repo.salvar(resultado); // grava no arquivo (acrescenta linha)
    }

    public String listarAlugueis() {
        return repo.listarTudo(); // retorna todo o histórico
    }
}
