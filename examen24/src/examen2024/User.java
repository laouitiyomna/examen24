package examen2024;

public class User {
    String name;
    boolean isSubscribed;

    Content[] watched = new Content[100];
    int countWatched = 0;

    public User(String name, boolean isSubscribed) {
        this.name = name;
        this.isSubscribed = isSubscribed;
    }

    boolean canPlay(Content c) {
        return isSubscribed || c.isFree;
    }

    void addWatchedContent(Content c) {
        watched[countWatched++] = c;
    }

    String[] getWatchedGenres() {
        String[] genres = new String[countWatched];
        int n = 0;

        for (int i = 0; i < countWatched; i++) {
            boolean exists = false;

            for (int j = 0; j < n; j++) {
                if (genres[j].equals(watched[i].genre)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                genres[n++] = watched[i].genre;
            }
        }

        String[] result = new String[n];
        for (int i = 0; i < n; i++) result[i] = genres[i];

        return result;
    }
}
