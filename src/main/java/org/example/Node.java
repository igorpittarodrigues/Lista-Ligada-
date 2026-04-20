package org.example;

public class Node {
    int valor;
    Node proximo;


    /* Todo node tem um valor e uma referência para o próximo */


    public Node(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}
/*      [10 | * ]   [20 | * ]         */