package com.example.screenmatch.modelo;

public class Episodio {
    private int numero;
    private String serie;
    private int totalDevisualizacoes;

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public void setTotalDevisualizacoes(int totalDevisualizacoes) {
        this.totalDevisualizacoes = totalDevisualizacoes;
    }

    public int getNumero() {
        return numero;
    }

    public String getSerie() {
        return serie;
    }

    public int getTotalDevisualizacoes() {
        return totalDevisualizacoes;
    }
}
