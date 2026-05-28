package src;

import java.util.ArrayList;

public class Grafo {

    private int[][] matriz;
    private ArrayList<Musica> musicas;

    public Grafo(ArrayList<Musica> musicas) {

        this.musicas = musicas;

        int tamanho = musicas.size();

        matriz = new int[tamanho][tamanho];
    }

    public void criarConexoes() {

        for (int i = 0; i < musicas.size(); i++) {

            for (int j = i + 1; j < musicas.size(); j++) {

                Musica m1 = musicas.get(i);
                Musica m2 = musicas.get(j);

                int similaridade = calcularSimilaridade(m1, m2);

                // cria aresta apenas se a similaridade for boa
                if (similaridade >= 5) {

                    matriz[i][j] = similaridade;
                    matriz[j][i] = similaridade;
                }
            }
        }
    }

    private int calcularSimilaridade(Musica m1, Musica m2) {

        int pontos = 0;

        // mesmo gênero
        if (m1.getGenero().equalsIgnoreCase(m2.getGenero())) {
            pontos += 3;
        }

        // mesmo artista
        if (m1.getArtista().equalsIgnoreCase(m2.getArtista())) {
            pontos += 2;
        }

        // energy parecida
        if (Math.abs(m1.getEnergy() - m2.getEnergy()) < 0.2) {
            pontos += 2;
        }

        // danceability parecida
        if (Math.abs(m1.getDanceability() - m2.getDanceability()) < 0.2) {
            pontos += 1;
        }

        // valence parecida
        if (Math.abs(m1.getValence() - m2.getValence()) < 0.2) {
            pontos += 1;
        }

        return pontos;
    }

    public int[][] getMatriz() {
        return matriz;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }
}