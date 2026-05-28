package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class LeitorCSV {

    public static ArrayList<Musica> carregarMusicas(String caminho) {

        ArrayList<Musica> musicas = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(caminho));

            String linha;

            // pula cabeçalho
            br.readLine();

            int id = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(",");

                if (dados.length < 7)
                    continue;

                String artista = dados[0];

                String nome = dados[1];

                int popularidade =
                        Integer.parseInt(dados[2]);

                double danceability =
                        Double.parseDouble(dados[3]);

                double energy =
                        Double.parseDouble(dados[4]);

                double valence =
                        Double.parseDouble(dados[5]);

                String genero = dados[6];

                Musica musica = new Musica(
                        id,
                        nome,
                        artista,
                        genero,
                        danceability,
                        energy,
                        valence,
                        popularidade
                );

                musicas.add(musica);

                id++;
            }

            br.close();

        } catch (Exception e) {

            System.out.println("Erro ao ler CSV");

            e.printStackTrace();
        }

        return musicas;
    }
}