package com.tecdes.aluguel.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AluguelRepository {

    
    private final String caminhoArquivo = "data/alugueis.txt";
    
    public void salvar(String registro) {
    try (FileWriter fw = new FileWriter(caminhoArquivo, true);
        BufferedWriter bw = new BufferedWriter(fw)) {
        bw.write(registro);
        bw.newLine();
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
    public List<String> listar() {
    List<String> registros = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
        String linha;
        while ((linha = br.readLine()) != null) {
            registros.add(linha);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return registros;
    
}}
