package com.example.screenmatch.calculadora;

import com.example.screenmatch.modelo.Filme;
import com.example.screenmatch.modelo.Serie;
import com.example.screenmatch.modelo.Titulo;

public class CalculadoraDeTempo {
    private int tempoTotal;

    public int getTempoTotal(){
        return tempoTotal;
    }

    public void inclui(Titulo titulo){
        tempoTotal += titulo.getDuracaoEmMinutos();
    }

}
