package com.example.screenmatch;

import com.example.screenmatch.excecao.ErroDeConversaoDeAnoException;
import com.example.screenmatch.modelo.Filme;
import com.example.screenmatch.modelo.Titulo;
import com.example.screenmatch.modelo.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalBuscaFilme {
    public static void main(String[] args) throws IOException, InterruptedException {
        String busca = "";
        List<Titulo> titulos = new ArrayList<>();
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();
        while (!busca.equals("sair")) {
            try {
                Scanner scanner = new Scanner(System.in);
                System.out.println("digite um titulo para busca (ou digite sair): ");
                busca = scanner.nextLine();
                if (busca.equalsIgnoreCase("sair")){
                    break;
                }
                String endereco = "http://www.omdbapi.com/?t=" + busca.replace(" ", "+") + "&apikey=37b7b775";
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                String body = response.body();
                System.out.println(body);

//        Titulo titulo = gson.fromJson(body, Titulo.class);
                TituloOmdb tituloOmdb = gson.fromJson(body, TituloOmdb.class);
                System.out.println("meu tituloOMdb: " + tituloOmdb);

                Titulo titulo = new Titulo(tituloOmdb);

                titulos.add(titulo);
                System.out.println(titulo);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Erro de formato de data: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Erro com o argumento de pesquisa: " + e.getMessage());
            } catch (ErroDeConversaoDeAnoException | IOException e) {
                e.printStackTrace();
            } catch (Exception e) {
                throw new RuntimeException("Erro: " + e.getMessage());
            }
        }
        System.out.println(titulos);
        FileWriter escrita = new FileWriter("filmes.json");
        escrita.write(gson.toJson(titulos));
        escrita.close();
        System.out.println("finalizado corretamente.");

    }
}
