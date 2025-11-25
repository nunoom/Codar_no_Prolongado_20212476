/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prolongado;

import java.util.concurrent.atomic.AtomicInteger;

/**
 *
 * @author nunomendes
 */

/**
 * Representa um cliente com um id único e numero de produtos.
 */
public class Cliente {
    private static final AtomicInteger contador = new AtomicInteger(0);

    private final int id;
    private final int numProdutos;

    public Cliente(int numProdutos) {
        this.id = contador.incrementAndGet();
        this.numProdutos = numProdutos;
    }

    public int getId() { return id; }

    public int getNumProdutos() { return numProdutos; }

    @Override
    public String toString() {
        return "C" + id + "(" + numProdutos + ")";
    }
}
