package src;

import java.util.ArrayList;

public class Grafo {

    private ArrayList<Musica> musicas;
    private int[][] matriz;

    public Grafo(ArrayList<Musica> musicas) {

        this.musicas = musicas;

        matriz =
                new int[musicas.size()]
                        [musicas.size()];
    }

    public void criarConexoes() {

        for (int i = 0; i < musicas.size(); i++) {

            for (int j = i + 1;
                 j < musicas.size();
                 j++) {

                int sim =
                        calcularSimilaridade(
                                musicas.get(i),
                                musicas.get(j));

                matriz[i][j] = sim;
                matriz[j][i] = sim;
            }
        }
    }

    private int calcularSimilaridade(
            Musica m1,
            Musica m2) {

        int pontos = 0;

        if (m1.getGenero()
                .equalsIgnoreCase(
                        m2.getGenero()))
            pontos += 3;

        if (m1.getArtista()
                .equalsIgnoreCase(
                        m2.getArtista()))
            pontos += 2;

        if (Math.abs(
                m1.getEnergy()
                        - m2.getEnergy())
                < 0.2)
            pontos += 2;

        if (Math.abs(
                m1.getDanceability()
                        - m2.getDanceability())
                < 0.2)
            pontos += 1;

        if (Math.abs(
                m1.getValence()
                        - m2.getValence())
                < 0.2)
            pontos += 1;

        return pontos;
    }

    /**
     * Método antigo para console
     */
    public void recomendarPorIndice(
            int indice,
            double[] ranks) {

        ArrayList<Integer> lista =
                new ArrayList<>();

        for (int i = 0;
             i < musicas.size();
             i++) {

            if (i != indice)
                lista.add(i);
        }

        lista.sort((a, b) -> {

            int simA =
                    matriz[indice][a];

            int simB =
                    matriz[indice][b];

            if (simA != simB)
                return simB - simA;

            return Double.compare(
                    ranks[b],
                    ranks[a]);
        });

        System.out.println(
                "\nMúsica escolhida:");

        System.out.println(
                musicas.get(indice));

        System.out.println(
                "\nTop 10 recomendações:\n");

        for (int i = 0;
             i < Math.min(10, lista.size());
             i++) {

            Musica m =
                    musicas.get(
                            lista.get(i));

            System.out.println(
                    (i + 1)
                            + " - "
                            + m);
        }
    }

    /**
     * Novo método para a interface gráfica
     */
    public ArrayList<Musica> recomendar(
            int indice,
            double[] ranks) {

        ArrayList<Integer> lista =
                new ArrayList<>();

        for (int i = 0;
             i < musicas.size();
             i++) {

            if (i != indice)
                lista.add(i);
        }

        lista.sort((a, b) -> {

            int simA =
                    matriz[indice][a];

            int simB =
                    matriz[indice][b];

            if (simA != simB)
                return simB - simA;

            return Double.compare(
                    ranks[b],
                    ranks[a]);
        });

        ArrayList<Musica> resultado =
                new ArrayList<>();

        for (int i = 0;
             i < Math.min(10, lista.size());
             i++) {

            resultado.add(
                    musicas.get(
                            lista.get(i)));
        }

        return resultado;
    }

    public boolean existeAresta(
            int i,
            int j) {

        return matriz[i][j] > 0;
    }

    public int contarConexoes(
            int v) {

        int total = 0;

        for (int i = 0;
             i < matriz.length;
             i++) {

            if (matriz[v][i] > 0)
                total++;
        }

        return total;
    }

    public int getQuantidade() {

        return musicas.size();
    }

    public ArrayList<Musica> getMusicas() {

        return musicas;
    }
}