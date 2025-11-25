/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prolongado;

import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author nunomendes
 */

public class Prolongado {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SIMULADOR DE FILAS DE SUPERMERCADO ===");
        System.out.print("Modo (1-Manual / 2-Automático): ");
        int modo = lerInteiro(1, 2);

        System.out.print("Tempo por produto (segundos) [5]: ");
        int tempoProd = lerInteiroOpcional(5);

        System.out.print("Número inicial de caixas [4]: ");
        int numCaixas = lerInteiroOpcional(4);

        Supermercado supermercado = new Supermercado(tempoProd, numCaixas);

        Persistencia.carregar(supermercado);

        if (modo == 1) {
            modoManual(supermercado);
        } else {
            System.out.print("Intervalo máximo entre clientes (seg) [15]: ");
            int intervaloMax = lerInteiroOpcional(15);
            modoAutomatico(supermercado, intervaloMax);
        }

        Persistencia.salvar(supermercado);
    }

    private static void modoManual(Supermercado s) {
        int op;
        do {
            s.mostrarFilas();
            System.out.println("1. Criar cliente");
            System.out.println("2. Adicionar caixa");
            System.out.println("3. Remover caixas vazias");
            System.out.println("4. Atender T segundos");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            op = lerInteiro(0, 4);

            switch (op) {
                case 1:
                    s.criarCliente();
                    break;
                case 2:
                    s.adicionarCaixa();
                    break;
                case 3:
                    s.removerCaixasVazias();
                    break;
                case 4: {
                    System.out.print("Quantos segundos atender? ");
                    int t = sc.nextInt();
                    sc.nextLine();
                    s.atenderTempo(t);
                    break;
                }
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (op != 0);
    }

    private static void modoAutomatico(Supermercado s, int intervaloMax) {
        System.out.println("\n=== MODO AUTOMÁTICO ===");
        System.out.println("A simulação irá executar 100 vezes.");
        System.out.println("Ctrl+C: Sair\n");

        Random rand = new Random();

        for (int i = 1; i <= 100; i++) {
            s.mostrarFilas();

            int tempoAteProximo = (intervaloMax > 1) ? rand.nextInt(intervaloMax) + 1 : 1;
            System.out.printf("Ciclo %3d | Próximo cliente em %2d segundos...\n", i, tempoAteProximo);

            pausar(tempoAteProximo * 1000L);

            s.criarCliente();
            s.atenderTempo(tempoAteProximo);
        }

        System.out.println("\nSimulação automática terminada comsucesso!");
    }

    private static int lerInteiro(int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (Exception ignored) {}
            System.out.print("Inválido. Tente novamente: ");
        }
    }

    private static int lerInteiroOpcional(int padrao) {
        String linha = sc.nextLine().trim();
        if (linha.isEmpty()) return padrao;
        try {
            return Integer.parseInt(linha);
        } catch (Exception e) {
            return padrao;
        }
    }

    private static void pausar(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
