package examen2024;

public class Main {
    public static void main(String[] args) {

        StreamingPlatform p = new StreamingPlatform(20, 10);

        // Ajouter contenus
        p.addContent(new Movie("Inception", "Sci-Fi", false, 148));
        p.addContent(new Serie("Stranger Things", "Thriller", false, 25, 50));
        p.addContent(new Movie("Charlie Chaplin", "Comedy", true, 75));
        p.addContent(new Serie("Friends", "Comedy", true, 236, 22));

        // Utilisateurs
        User imene = new User("Imene", false);
        User jihene = new User("Jihene", true);

        p.addUser(imene);
        p.addUser(jihene);

        // Tests
        try {
            p.playContent(imene, "Inception");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            p.playContent(imene, "Charlie Chaplin");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            p.playContent(jihene, "Stranger Things");
            p.playContent(jihene, "Friends");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Recommandations
        System.out.println("\nRecommandations pour Jihene :");
        Content[] recs = p.getRecommendations(jihene);

        for (Content c : recs) {
            System.out.println("- " + c.title);
        }
    }
}
