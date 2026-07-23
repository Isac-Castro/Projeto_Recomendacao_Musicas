package src;

public class Musica {

    private int id;
    private String nome;
    private String artista;
    private String genero;
    private int popularidade;

    private double danceability;
    private double energy;
    private double valence;

    public Musica(int id,
                  String nome,
                  String artista,
                  String genero,
                  double danceability,
                  double energy,
                  double valence,
                  int popularidade) {

        this.id = id;
        this.nome = nome;
        this.artista = artista;
        this.genero = genero;
        this.danceability = danceability;
        this.energy = energy;
        this.valence = valence;
        this.popularidade = popularidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getArtista() {
        return artista;
    }

    public String getGenero() {
        return genero;
    }

    public double getDanceability() {
        return danceability;
    }

    public double getEnergy() {
        return energy;
    }

    public double getValence() {
        return valence;
    }

    public int getPopularidade() {
        return popularidade;
    }

    @Override
    public String toString() {

        return nome + " - " + artista;
    }
}