package com.blackjack.model;

public enum Rank {
    DOIS(2, "2"),
    TRES(3, "3"),
    QUATRO(4, "4"),
    CINCO(5, "5"),
    SEIS(6, "6"),
    SETE(7, "7"),
    OITO(8, "8"),
    NOVE(9, "9"),
    DEZ(10, "10"),
    VALETE(10, "J"),
    DAMA(10, "Q"),
    REI(10, "K"),
    AS(11, "A");

    public final int valor;
    public final String display;

    Rank(int valor, String display) {
        this.valor = valor;
        this.display = display;
    }
}