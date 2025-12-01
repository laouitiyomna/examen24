package examen2024;

public class Movie extends Content {
    int duration;

    public Movie(String title, String genre, boolean isFree, int duration) {
        super(title, genre, isFree);
        this.duration = duration;
    }

    @Override
    void afficheDetails() {
        System.out.println("Film | Titre : " + title + " | Genre : " + genre +
                " | Durée : " + duration + " min");
    }

    @Override
    public int getDuration() {
        return duration;
    }
}