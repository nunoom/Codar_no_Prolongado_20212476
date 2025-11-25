/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prolongado;

import java.util.*;
import java.io.*;
import prolongado.Caixa;
/**
 *
 * @author nunomendes
 */

public class Supermercado {
    private final List<Caixa> caixas = new ArrayList<>();
    private final int tempoPorProduto;
    private final Random rand = new Random();

    public Supermercado(int tempoPorProduto, int numCaixasIniciais) {
        this.tempoPorProduto = tempoPorProduto;
        for (int i = 1; i <= numCaixasIniciais; i++) {
            caixas.add(new Caixa(i));
        }
    }

    public void mostrarFilas() {
        System.out.println("\n=== ESTADO ATUAL DAS CAIXAS ===");
        for (Caixa c : caixas) {
            System.out.println(c);
            System.out.print("   ");
            for (Cliente cli : c.getFila()) {
                System.out.print(" -> " + cli);
            }
            System.out.println(c.getTamanhoFila() == 0 ? "   (vazia)" : "");
        }
        System.out.println("================================\n");
    }

    public void criarCliente() {
        int produtos = rand.nextInt(119) + 2;
        Cliente novo = new Cliente(produtos);

        Caixa menorFila = caixas.get(0);
        for (Caixa c : caixas) {
            if (c.getTamanhoFila() < menorFila.getTamanhoFila()) {
                menorFila = c;
            }
        }

        menorFila.adicionarCliente(novo, tempoPorProduto);
        System.out.printf("Cliente %s (%d produtos) entrou na Caixa %d%n",
                novo, produtos, menorFila.getId());
    }

    public void adicionarCaixa() {
        int novoId = caixas.size() + 1;
        caixas.add(new Caixa(novoId));
        System.out.println("Caixa " + novoId + " adicionada.");
    }

    public void removerCaixasVazias() {
        int antes = caixas.size();
        caixas.removeIf(Caixa::estaVazia);
        int removidas = antes - caixas.size();

        if (removidas > 0) {
            System.out.println("Removidas " + removidas + " caixa(s) vazia(s).");
        } else {
            System.out.println("Não há caixas vazias para remover.");
        }
    }

    public void atenderTempo(int segundos) {
        System.out.printf("Avançando %d segundos...%n", segundos);
        for (Caixa c : caixas) {
            c.avancarTempo(segundos, tempoPorProduto);
        }
    }

    public List<Caixa> getCaixas() { return caixas; }
}
