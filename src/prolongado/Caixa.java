/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prolongado;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author nunomendes
 */

/**
 * Representa uma caixa/checkout do supermercado.
 */
public class Caixa {
    private final int id;
    private final Queue<Cliente> fila = new LinkedList<>();

    // estatísticas
    private int numClientesAtendidos = 0;
    private long tempoTotalAtendimento = 0; // em segundos
    private double tempoMedioAtendimento = 0.0;

    // tempo restante (em segundos) para o cliente no topo da fila
    private int tempoRestanteTopo = 0;

    public Caixa(int id) {
        this.id = id;
    }

    // Retorna o tamanho atual da fila (usa fila.size())
    public int getTamanhoFila() { return fila.size(); }

    public int getId() { return id; }

    // Retorna uma cópia da fila para não expor a estrutura interna
    public Queue<Cliente> getFila() { return new LinkedList<>(fila); }

    public int getNumClientesAtendidos() { return numClientesAtendidos; }

    public long getTempoTotalAtendimento() { return tempoTotalAtendimento; }

    public double getTempoMedioAtendimento() { return tempoMedioAtendimento; }

    public int getTempoRestanteTopo() { return tempoRestanteTopo; }

    /**
     * Adiciona cliente à fila.
     * Se a fila estava vazia, inicializa tempoRestanteTopo com o tempo necessário
     * para esse cliente (numProdutos * tempoPorProduto).
     */
    public void adicionarCliente(Cliente c, int tempoPorProduto) {
        if (fila.isEmpty()) {
            this.tempoRestanteTopo = c.getNumProdutos() * tempoPorProduto;
        }
        fila.add(c);
    }

    /**
     * Atende (remove) o cliente do início da fila.
     * Atualiza estatísticas: número atendidos, tempo total e tempo médio.
     * Atualiza tempoRestanteTopo para o próximo cliente (ou 0 se não houver).
     */
    public Cliente atenderCliente(int tempoPorProduto) {
        Cliente atendido = fila.poll();
        if (atendido != null) {
            numClientesAtendidos++;
            long tempoGasto = (long) atendido.getNumProdutos() * tempoPorProduto;
            tempoTotalAtendimento += tempoGasto;
            tempoMedioAtendimento = (double) tempoTotalAtendimento / numClientesAtendidos;

            Cliente proximo = fila.peek();
            tempoRestanteTopo = proximo != null ? proximo.getNumProdutos() * tempoPorProduto : 0;
        }
        return atendido;
    }

    /**
     * Avança o atendimento por 'segundos'. Se o tempo for suficiente para terminar
     * o cliente atual, passa para o próximo (pode procesar vários clientes).
     */
    public void avancarTempo(int segundos, int tempoPorProduto) {
        if (tempoRestanteTopo <= 0) return;

        if (segundos >= tempoRestanteTopo) {
            // termina o cliente atual
            segundos -= tempoRestanteTopo;
            atenderCliente(tempoPorProduto);

            // se ainda houver segundos e ainda houver fila, continua
            if (segundos > 0 && !fila.isEmpty()) {
                // atualiza tempoRestanteTopo foi feito dentro de atenderCliente
                avancarTempo(segundos, tempoPorProduto);
            }
        } else {
            // parcial do atendimento do cliente atual
            tempoRestanteTopo -= segundos;
            tempoTotalAtendimento += segundos; // contabiliza tempo parcial
            if (numClientesAtendidos > 0) {
                tempoMedioAtendimento = (double) tempoTotalAtendimento / numClientesAtendidos;
            }
        }
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    /**
     * Restaura estatísticas a partir de persistência.
     * Usado ao carregar estado do ficheiro.
     */
    public void restaurarEstado(int numAtendidos, long tempoTotal) {
        this.numClientesAtendidos = numAtendidos;
        this.tempoTotalAtendimento = tempoTotal;
        this.tempoMedioAtendimento = numAtendidos == 0 ? 0.0 : (double) tempoTotal / numAtendidos;
    }

    @Override
    public String toString() {
        return String.format("Caixa %2d | Fila: %2d | Atendidos: %3d | Tempo médio: %6.1fs",
                id, getTamanhoFila(), numClientesAtendidos,
                numClientesAtendidos == 0 ? 0.0 : tempoMedioAtendimento);
    }
}

