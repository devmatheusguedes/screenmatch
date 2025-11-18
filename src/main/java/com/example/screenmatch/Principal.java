package com.example.screenmatch;

import com.example.screenmatch.calculadora.CalculadoraDeTempo;
import com.example.screenmatch.calculadora.FiltroRecomendacao;
import com.example.screenmatch.modelo.Filme;
import com.example.screenmatch.modelo.Titulo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class Principal {
    public static void main(String[] args) {
        Filme filme = new Filme("Rio", 2004);
        filme.setDuracaoEmMinutos(500);
        filme.setIncludeNoPlane(true);
        filme.avalia(10);

        Filme filme2 = new Filme("PePa", 1999);
        filme2.setDuracaoEmMinutos(500);
        filme2.setIncludeNoPlane(true);
        filme2.avalia(10);

        Filme filme3 = new Filme("Madagascar", 2003);
        filme3.setDuracaoEmMinutos(500);
        filme3.setIncludeNoPlane(true);
        filme3.avalia(10);

        ArrayList<Filme> filmes = new ArrayList<>();
        filmes.add(filme);
        filmes.add(filme2);
        filmes.add(filme3);



        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(filme);
        calculadora.getTempoTotal();

        FiltroRecomendacao filtroRecomendacao = new FiltroRecomendacao();
        filtroRecomendacao.filtra(filme);

        System.out.println("filmes: " + filmes);

        ArrayList<Titulo> titulos = new ArrayList<>();
        titulos.add(filme);
        titulos.add(filme2);
        titulos.add(filme3);
        System.out.println("Lista de titulos sem ordenação: " + titulos);
        Collections.sort(titulos);
        System.out.println("Lista de titulos ordenada: " + titulos);

        titulos.sort(Comparator.comparing(Titulo::getAnoDeLancamento));
        System.out.println("comparanto lista de titulos por ano de lançamento: ");
        System.out.println(titulos);

    }
}
