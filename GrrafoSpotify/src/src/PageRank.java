package src;

public class PageRank {

    public static double[] calcular(Grafo grafo,
                                    int iteracoes) {

        int n = grafo.getMusicas().size();

        double[] rank = new double[n];

        // valor inicial
        for (int i = 0; i < n; i++) {
            rank[i] = 1.0 / n;
        }

        for (int it = 0; it < iteracoes; it++) {

            double[] novoRank = new double[n];

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (grafo.getMatriz()[j][i] > 0) {

                        int conexoes = contarConexoes(
                                grafo, j);

                        if (conexoes > 0) {

                            novoRank[i] +=
                                    rank[j] / conexoes;
                        }
                    }
                }
            }

            rank = novoRank;
        }

        return rank;
    }

    private static int contarConexoes(
            Grafo grafo,
            int vertice) {

        int total = 0;

        for (int i = 0;
             i < grafo.getMusicas().size();
             i++) {

            if (grafo.getMatriz()[vertice][i] > 0) {
                total++;
            }
        }

        return total;
    }
}
