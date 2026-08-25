package com.blackjack.model;

import java.util.*;

public class Baralho {
    private final Stack<Carta> cartas = new Stack<>();

    public Baralho() {
        reiniciar();
    }

    public void reiniciar() {
        cartas.clear();
        for (Nipe nipe : Nipe.values()) {
            for (Rank rank : Rank.values()) {
                cartas.push(new Carta(nipe, rank));
            }
        }
        Collections.shuffle(cartas);
    }

    public Carta comprar() {
        return cartas.isEmpty() ? null : cartas.pop();
    }
}