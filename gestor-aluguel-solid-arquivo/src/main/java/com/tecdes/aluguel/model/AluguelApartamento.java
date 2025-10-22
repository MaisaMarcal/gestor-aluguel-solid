package com.tecdes.aluguel.model;

public class AluguelApartamento implements  Aluguel{

        private double valorMensal;
        private int meses;
    
        public AluguelApartamento(double valorMensal, int meses) {
            this.valorMensal = valorMensal;
            this.meses = meses;
        }

    @Override
    public  String calcular() {
        double total = (valorMensal * meses) + 100; // taxa de condomínio, por exemplo
        return String.format("Aluguel de APARTAMENTO por %d meses: R$ %.2f", meses, total);
    }
    
    }
    

    
    

