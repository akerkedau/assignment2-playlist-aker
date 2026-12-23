public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds; // 0 means the length is unknown
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }

        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        } else {
            this.artist = artist;
        }

        if (seconds >= 1 && seconds <= 3600) {
            this.seconds = seconds;
        } else {
            this.seconds = 0;
        }

        this.plays = 0;
        this.likes = 0;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPlays() {
        return plays;
    }

    public int getLikes() {
        return likes;
    }

    public void play() {
        plays++;
    }

    // at most one like per play
    public boolean like() {
        if (likes == plays) {
            return false;
        }
        likes++;
        return true;
    }

    public double likeRate() {
        if (plays == 0) {
            return 0.0;
        }
        return (double) likes / plays; // without the cast int / int loses the fraction
    }

    public String duration() {
        if (seconds == 0) {
            return "-:--";
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    @Override
    public String toString() {
        return title + " - " + artist.getName() + " [" + duration() + "], plays: " + plays + ", likes: " + likes;
    }
}
