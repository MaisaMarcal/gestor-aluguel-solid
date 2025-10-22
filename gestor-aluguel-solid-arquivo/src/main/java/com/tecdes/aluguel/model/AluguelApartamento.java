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
        return String.format("Aluguel de APARTAMENTO por %d meses: R$ %.2f", meses, total);//%d → indica um número inteiro (no caso, quantidade de meses).
        //%.2f → indica um número decimal (float/double) com 2 casas decimais (no caso, valor total).
        // String.format substitui os marcadores de formato (%d, %.2f, etc.) pelos valores que é passado depois da vírgula.
    }
    
    }
    

    
    

