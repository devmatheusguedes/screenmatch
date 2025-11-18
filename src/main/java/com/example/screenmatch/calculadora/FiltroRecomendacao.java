package com.example.screenmatch.calculadora;

import com.example.screenmatch.modelo.Classificavel;

public class FiltroRecomendacao {
    private String recomendacao;

    public void filtra(Classificavel classificavel){
        if (classificavel.getClassificacao() >= 4){
            System.out.println("Está entre os preferidos do momento.");
        } else if (classificavel.getClassificacao() >= 2) {
            System.out.println("muito avaliado no momento.");
        }else {
            System.out.println("Coloque na sua lista para assistir depois.");
        }
    }
}
