package examen2024;

public abstract class Content implements Streamable {
    String title;
    String genre;
    boolean isFree;

    public Content(String title, String genre, boolean isFree) {
        this.title = title;
        this.genre = genre;
        this.isFree = isFree;
    }

    @Override
    public void play() {
        System.out.println("Lecture de : " + title);
        afficheDetails();
    }

    abstract void afficheDetails();
}