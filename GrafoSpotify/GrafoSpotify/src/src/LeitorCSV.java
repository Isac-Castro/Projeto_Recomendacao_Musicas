package src;

import java.io.*;
import java.util.*;

public class LeitorCSV {

    public static ArrayList<Musica> carregarMusicas(String caminho) {

        ArrayList<Musica> musicas = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(caminho));

            br.readLine();

            String linha;

            int id = 0;

            while ((linha = br.readLine()) != null) {

                String[] dados =
                        linha.split(
                                ",(?=([^\"]*\"[^\"]*\")*[^\"]*$)"
                        );

                if (dados.length < 7)
                    continue;

                String artista =
                        dados[0].replace("\"", "");

                String nome =
                        dados[1].replace("\"", "");

                int popularidade =
                        Integer.parseInt(
                                dados[2].trim());

                double danceability =
                        Double.parseDouble(
                                dados[3].trim());

                double energy =
                        Double.parseDouble(
                                dados[4].trim());

                double valence =
                        Double.parseDouble(
                                dados[5].trim());

                String genero =
                        dados[6].replace("\"", "");

                musicas.add(
                        new Musica(
                                id,
                                nome,
                                artista,
                                genero,
                                danceability,
                                energy,
                                valence,
                                popularidade
                        )
                );

                id++;
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return musicas;
    }
}