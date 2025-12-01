package examen2024;

public class Serie extends Content {
    int nbEpisodes;
    int dureeEpisode;

    public Serie(String title, String genre, boolean isFree, int nbEpisodes, int dureeEpisode) {
        super(title, genre, isFree);
        this.nbEpisodes = nbEpisodes;
        this.dureeEpisode = dureeEpisode;
    }

    @Override
    void afficheDetails() {
        System.out.println("Série | Titre : " + title + " | Genre : " + genre +
                " | Episodes : " + nbEpisodes +
                " | Durée totale : " + getDuration() + " min");
    }

    @Override
    public int getDuration() {
        return nbEpisodes * dureeEpisode;
    }
}
