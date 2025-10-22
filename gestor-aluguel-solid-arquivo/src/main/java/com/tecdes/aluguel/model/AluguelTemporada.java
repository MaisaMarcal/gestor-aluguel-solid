package com.tecdes.aluguel.model;

public class AluguelTemporada implements Aluguel {

    private double valorDiaria;
    private int dias;

    public AluguelTemporada(double valorDiaria, int dias) {
        this.valorDiaria = valorDiaria;
        this.dias = dias;
    }

    @Override
    public String calcular() {
        double total = valorDiaria * dias;
        return String.format("Aluguel de TEMPORADA por %d dias: R$ %.2f", dias, total);
    }
}
