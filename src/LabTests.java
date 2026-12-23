public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        copyCases();

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }

    private static void normalCases() {
        System.out.println("== normal ==");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist toString with a year", aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", aru, 185);
        check("duration of 185 is 3:05", a.duration().equals("3:05"));
        check("song keeps the same artist object", a.getArtist() == aru);

        a.play();
        a.play();
        check("like after a play works", a.like() && a.getLikes() == 1);
        check("likeRate 1 of 2 is 0.5", a.likeRate() == 0.5);

        Song b = new Song("B", aru, 60);
        Song c = new Song("C", aru, 100);
        Playlist p = new Playlist("P", 5);
        check("add returns true", p.add(a) && p.add(b) && p.add(c) && p.getCount() == 3);
        check("totalSeconds is the sum", p.totalSeconds() == 345);
        check("mostPlayed finds the maximum", p.mostPlayed() == a);
        check("playlist toString", p.toString().equals("P: 3 / 5 songs, total 5:45"));

        Playlist other = new Playlist("Other", 5);
        other.add(b);
        p.playAll();
        other.playAll();
        check("shared song counts plays from both playlists",
                b.getPlays() == 2 && p.get(1) == other.get(0));

        check("moveUp swaps two songs", p.moveUp(2) && p.get(1) == c && p.get(2) == b);
        check("remove from the middle leaves no gap",
                p.remove(1) == c && p.getCount() == 2 && p.get(0) == a && p.get(1) == b && p.get(2) == null);
    }

    private static void boundaryCases() {
        System.out.println("== boundary ==");
        check("debut years 1900 and 2026 are kept",
                new Artist("x", "y", 1900).getDebutYear() == 1900
                        && new Artist("x", "y", 2026).getDebutYear() == 2026);
        check("debut years 1899 and 2027 become 0",
                new Artist("x", "y", 1899).getDebutYear() == 0
                        && new Artist("x", "y", 2027).getDebutYear() == 0);

        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("isActiveIn starts in the debut year", aru.isActiveIn(2018) && !aru.isActiveIn(2017));

        check("lengths 1 and 3600 are kept",
                new Song("s", aru, 1).getSeconds() == 1 && new Song("s", aru, 3600).getSeconds() == 3600);
        check("lengths 0 and 3601 become 0",
                new Song("s", aru, 0).getSeconds() == 0 && new Song("s", aru, 3601).getSeconds() == 0);

        Song s = new Song("s", aru, 60);
        check("likeRate without plays is 0.0", s.likeRate() == 0.0);
        s.play();
        check("second like after one play is refused", s.like() && !s.like() && s.getLikes() == 1);

        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("p", 0).getCapacity() == 1 && new Playlist("p", 101).getCapacity() == 100);

        Playlist full = new Playlist("p", 1);
        full.add(s);
        check("add to a full playlist is refused",
                !full.add(new Song("t", aru, 60)) && full.getCount() == 1);
        check("remove the last song of a full playlist",
                full.remove(0) == s && full.getCount() == 0 && full.get(0) == null);
        check("mostPlayed of an empty playlist is null", full.mostPlayed() == null);

        Playlist tie = new Playlist("p", 3);
        Song first = new Song("first", aru, 60);
        tie.add(first);
        tie.add(new Song("second", aru, 60));
        check("mostPlayed returns the first one on a tie", tie.mostPlayed() == first);
        check("moveUp(0) and moveUp(count) change nothing",
                !tie.moveUp(0) && !tie.moveUp(2) && tie.get(0) == first);
    }

    private static void invalidCases() {
        System.out.println("== invalid ==");
        Artist bad = new Artist(null, "  ", -1);
        check("invalid artist gets unknown values",
                bad.getName().equals("Unknown artist") && bad.getGenre().equals("other") && bad.getDebutYear() == 0);
        check("artist toString without a year", bad.toString().equals("Unknown artist (other)"));
        check("artist with an unknown year is never active", !bad.isActiveIn(2026));

        Song song = new Song(" ", null, -5);
        check("invalid song gets unknown values",
                song.getTitle().equals("Untitled") && song.getArtist().getName().equals("Unknown artist")
                        && song.getSeconds() == 0);
        check("unknown length is shown as -:--", song.duration().equals("-:--"));
        check("like without plays is refused", !song.like() && song.getLikes() == 0);

        Playlist p = new Playlist(null, -10);
        check("invalid playlist gets default values",
                p.getName().equals("New playlist") && p.getCapacity() == 1);

        Playlist q = new Playlist("q", 5);
        check("add(null) is refused", !q.add(null) && q.getCount() == 0);
        q.add(song);
        check("the same object is refused", !q.add(song) && q.getCount() == 1);
        check("an equal but different object is accepted", q.add(new Song(" ", null, -5)) && q.getCount() == 2);
        check("get with a bad index is null", q.get(-1) == null && q.get(2) == null);
        check("remove with a bad index changes nothing",
                q.remove(-1) == null && q.remove(2) == null && q.getCount() == 2);
    }

    private static void copyCases() {
        System.out.println("== copy ==");
        Playlist p = new Playlist("p", 5);
        Song s = new Song("s", null, 60);
        p.add(s);
        Song[] copy = p.getSongs();
        check("getSongs has length count and the same objects", copy.length == 1 && copy[0] == s);
        copy[0] = null;
        check("changing the copy does not change the playlist", p.get(0) == s && p.getCount() == 1);
    }
}
