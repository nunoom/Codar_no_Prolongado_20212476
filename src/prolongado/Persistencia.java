/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prolongado;

/**
 *
 * @author nunomendes
 */

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Persistencia {
    private static final String FILE = "supermercado.dat";

    // Salva número de caixas seguido das estatísticas por caixa (numAtendidos,tempoTotal)
    public static void salvar(Supermercado s) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            List<Caixa> caixas = s.getCaixas();
            pw.println(caixas.size());
            for (Caixa c : caixas) {
                pw.println(c.getNumClientesAtendidos() + "," + c.getTempoTotalAtendimento());
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar estado: " + e.getMessage());
        }
    }

    // Carrega e aplica estado às caixas do supermercado
    public static void carregar(Supermercado s) {
        File f = new File(FILE);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linha = br.readLine();
            if (linha == null) return;
            int nCaixasArquivo = Integer.parseInt(linha.trim());

            List<String> linhas = new ArrayList<>();
            String l;
            while ((l = br.readLine()) != null) linhas.add(l.trim());

            // Aplica somente se o número de caixas no ficheiro for <= caixas atuais.
            if (nCaixasArquivo <= s.getCaixas().size()) {
                for (int i = 0; i < nCaixasArquivo; i++) {
                    String[] parts = linhas.get(i).split(",");
                    int atendidos = Integer.parseInt(parts[0].trim());
                    long tempoTotal = Long.parseLong(parts[1].trim());
                    s.getCaixas().get(i).restaurarEstado(atendidos, tempoTotal);
                }
                System.out.println("Estado carregado do ficheiro.");
            } else {
                System.out.println("Ficheiro tem mais caixas do que a configuração atual. Ignorando carregamento automático.");
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar estado: " + e.getMessage());
        }
    }
}

