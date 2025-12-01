package examen2024;

public class StreamingPlatform {
    Content[] contents;
    User[] users;

    int countContents = 0;
    int countUsers = 0;

    public StreamingPlatform(int maxContents, int maxUsers) {
        contents = new Content[maxContents];
        users = new User[maxUsers];
    }

    void addContent(Content c) {
        contents[countContents++] = c;
    }

    void addUser(User u) {
        users[countUsers++] = u;
    }

    Content findContent(String title) throws ContentNotFoundException {
        for (int i = 0; i < countContents; i++) {
            if (contents[i].title.equalsIgnoreCase(title))
                return contents[i];
        }
        throw new ContentNotFoundException("Contenu non trouvé : " + title);
    }

    void playContent(User user, String title) throws Exception {
        Content c = findContent(title);

        if (!user.canPlay(c)) {
            throw new AccessDeniedException("Accès refusé : contenu payant !");
        }

        c.play();
        user.addWatchedContent(c);
    }

    Content[] getRecommendations(User user) {
        String[] genres = user.getWatchedGenres();
        Content[] recs = new Content[10];
        int n = 0;

        for (int i = 0; i < countContents && n < 10; i++) {

            Content c = contents[i];
            boolean match = false;

            for (String g : genres) {
                if (c.genre.equals(g))
                    match = true;
            }

            if (match) {
                boolean already = false;

                for (int k = 0; k < user.countWatched; k++) {
                    if (user.watched[k].title.equals(c.title))
                        already = true;
                }

                if (!already) recs[n++] = c;
            }
        }

        Content[] result = new Content[n];
        for (int i = 0; i < n; i++) result[i] = recs[i];

        return result;
    }
}
