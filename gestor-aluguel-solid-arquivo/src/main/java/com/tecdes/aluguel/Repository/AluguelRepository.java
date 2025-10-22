package com.tecdes.aluguel.repository;

import java.io.*;
import java.nio.file.*;

public class AluguelRepository {

    private final Path pastaData;
    private final Path arquivoAlugueis;

    public AluguelRepository() {
        this.pastaData = Paths.get(System.getProperty("user.dir"), "data");
        this.arquivoAlugueis = pastaData.resolve("alugueis.txt");
        criarArquivoSeNaoExistir();
    }

    private void criarArquivoSeNaoExistir() {
        try {
            if (!Files.exists(pastaData)) {
                Files.createDirectories(pastaData);
            }
            if (!Files.exists(arquivoAlugueis)) {
                Files.createFile(arquivoAlugueis);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Adiciona uma nova linha ao arquivo sem apagar o conteúdo anterior.
     */
    public void salvar(String texto) {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(arquivoAlugueis.toFile(), true))) { // append = true
            bw.write(texto);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lê todo o conteúdo do arquivo (histórico completo).
     */
    public String listarTudo() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivoAlugueis.toFile()))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                sb.append(linha).append(System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }
}
