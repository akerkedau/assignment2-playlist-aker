public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "folk rock", 2009);
        System.out.println(aru);
        System.out.println(steppe);

        // the first two songs share one artist object
        Song akerke = new Song("Akerke", aru, 185);
        Song nightBus = new Song("Night Bus", aru, 212);
        Song wideSky = new Song("Wide Sky", steppe, 247);
        Song firstSnow = new Song("First Snow", steppe, 178);
        System.out.println(akerke);
        System.out.println(nightBus);
        System.out.println(wideSky);
        System.out.println(firstSnow);
        System.out.println("Same artist object: " + (akerke.getArtist() == nightBus.getArtist()));

        System.out.println();
        System.out.println("=== Invalid input ===");
        Artist badArtist = new Artist("  ", null, 1700);
        Song badSong = new Song("", null, -5);
        System.out.println("Artist: " + badArtist);
        System.out.println("Song:   " + badSong);

        System.out.println();
        System.out.println("=== Two playlists, one shared song ===");
        Playlist morning = new Playlist("Morning", 5);
        Playlist road = new Playlist("Road trip", 3);
        morning.add(akerke);
        morning.add(nightBus);
        morning.add(wideSky);
        road.add(firstSnow);
        road.add(akerke); // the same object is already in "Morning"
        System.out.println("Add Akerke to Morning again: " + morning.add(akerke));

        morning.playAll();
        morning.playAll();
        road.playAll();
        akerke.like();
        akerke.like();
        nightBus.like();
        System.out.println("Like a song with no free plays: " + badSong.like());
        System.out.println("Like rate of Akerke: " + akerke.likeRate());
        morning.printReport();
        road.printReport();

        System.out.println();
        System.out.println("=== Shared song ===");
        System.out.println("Plays in Morning:   " + morning.get(0).getPlays());
        System.out.println("Plays in Road trip: " + road.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == road.get(1)));

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        System.out.println("moveUp(2): " + morning.moveUp(2));
        System.out.println("moveUp(0): " + morning.moveUp(0));
        morning.printReport();
        System.out.println("remove(0):  " + morning.remove(0));
        System.out.println("remove(10): " + morning.remove(10));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change:  " + copy[0]);
        System.out.println("get(0) in the playlist:    " + morning.get(0));
        System.out.println("Count is still: " + morning.getCount());
    }
}
