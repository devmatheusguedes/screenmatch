package com.example.screenmatch.excecao;

public class ErroDeConversaoDeAnoException extends RuntimeException{
    String mensagem;
    public ErroDeConversaoDeAnoException(String mensagem){
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
