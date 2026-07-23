package src;

public class PageRank {

    public static double[] calcular(
            Grafo grafo,
            int iteracoes) {

        int n = grafo.getQuantidade();

        double[] rank = new double[n];

        for (int i = 0; i < n; i++) {

            rank[i] = 1.0 / n;
        }

        for (int k = 0; k < iteracoes; k++) {

            double[] novo = new double[n];

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (grafo.existeAresta(j, i)) {

                        int grau =
                                grafo.contarConexoes(j);

                        if (grau > 0) {

                            novo[i] +=
                                    rank[j] / grau;
                        }
                    }
                }
            }

            rank = novo;
        }

        return rank;
    }
}