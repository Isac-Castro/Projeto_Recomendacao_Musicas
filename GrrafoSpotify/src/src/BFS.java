package src;

import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    public static void recomendar(Grafo grafo, int origem) {

        boolean[] visitado = new boolean[grafo.getMusicas().size()];

        Queue<Integer> fila = new LinkedList<>();

        visitado[origem] = true;

        fila.add(origem);

        System.out.println("Músicas recomendadas:");

        while (!fila.isEmpty()) {

            int atual = fila.poll();

            for (int i = 0; i < grafo.getMusicas().size(); i++) {

                if (grafo.getMatriz()[atual][i] > 0 && !visitado[i]) {

                    visitado[i] = true;

                    fila.add(i);

                    System.out.println(
                        grafo.getMusicas().get(i)
                    );
                }
            }
        }
    }
}