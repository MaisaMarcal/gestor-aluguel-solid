package com.tecdes.aluguel.model;

public class AluguelComercial implements Aluguel {

        private double valorMensal;
        private int meses;
    
        public AluguelComercial(double valorMensal, int meses) {
            this.valorMensal = valorMensal;
            this.meses = meses;
        }

    @Override
    public  String calcular() {
        double total = (valorMensal * meses) * 1.1; // taxa extra de 10%
        return String.format("Aluguel COMERCIAL por %d meses: R$ %.2f", meses, total);
    }
    
        }
    
    
    
