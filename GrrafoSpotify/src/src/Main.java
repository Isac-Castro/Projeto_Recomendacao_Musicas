package src;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Musica> musicas =
                LeitorCSV.carregarMusicas(
                        "dataset_reduzido.csv"
                );

        System.out.println(
                "Músicas carregadas: "
                        + musicas.size()
        );

        Grafo grafo = new Grafo(musicas);

        grafo.criarConexoes();

        BFS.recomendar(grafo, 0);
    }
}