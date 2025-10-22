package com.tecdes.aluguel.model;



public class AluguelCasa implements Aluguel {
    private double valorMensal;
    private int meses;

    public AluguelCasa(double valorMensal, int meses) {
        this.valorMensal = valorMensal;
        this.meses = meses;
    }
    @Override
    public  String calcular() {
        double total = valorMensal * meses;
        return String.format("Aluguel de CASA por %d meses: R$ %.2f", meses, total);
    }
}


    

