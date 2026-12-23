public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a = new Artist("Kai", "indie", 2022);
        Song x = new Song("Dawn", a, 185);
        Song y = new Song("Rain", a, 60);
        Song z = new Song("Rain", a, 60);
        Playlist p = new Playlist("Mix", 4);
        check("Artist details", a.toString().equals("Kai (indie, since 2022)"));
        check("Debut year included", a.isActiveIn(2022) && !a.isActiveIn(2021));
        check("Artist reference and duration", x.getArtist() == a && x.duration().equals("3:05"));
        check("Add distinct objects with equal titles", p.add(x) && p.add(y) && p.add(z));
        check("Total length", p.totalSeconds() == 305);
        p.playAll();
        check("Play each song once", x.getPlays() == 1 && y.getPlays() == 1 && z.getPlays() == 1);
        check("First wins a tie", p.mostPlayed() == x);
        Playlist q = new Playlist("Second", 1);
        q.add(y);
        q.playAll();
        check("Shared play count", p.get(1) == q.get(0) && y.getPlays() == 2);
        check("Most played", p.mostPlayed() == y);
        check("Fractional like rate", y.like() && y.likeRate() == 0.5);
        check("Swap neighbors", p.moveUp(1) && p.get(0) == y && p.get(1) == x);
        check("Remove middle and close gap", p.remove(1) == x && p.get(1) == z && p.getCount() == 2);
        Song[] copy = p.getSongs();
        check("Copy holds original songs", copy.length == 2 && copy[0] == y && copy[1] == z);
        copy[0] = null;
        check("Changing copy leaves playlist intact", p.get(0) == y);

        // Boundary cases
        Playlist empty = new Playlist(null, 0);
        check("Empty playlist", empty.mostPlayed() == null && empty.getSongs().length == 0);
        check("Capacity limits", empty.getCapacity() == 1 && new Playlist("Big", 101).getCapacity() == 100);
        check("Full playlist", !q.add(x) && q.getCount() == 1);
        check("First cannot move up", !p.moveUp(0) && p.get(0) == y);
        check("One like per play", y.like() && !y.like() && y.getLikes() == 2);
        Song shortSong = new Song("Short", a, 1);
        check("No plays", !shortSong.like() && shortSong.likeRate() == 0.0);
        check("Length limits", shortSong.duration().equals("0:01")
                && new Song("Long", a, 3600).duration().equals("60:00"));
        check("Debut limits", new Artist("A", "B", 1900).isActiveIn(1900)
                && new Artist("A", "B", 2026).isActiveIn(2026));
        check("Remove last and reuse space", q.remove(0) == y && q.add(z) && q.get(0) == z);

        // Invalid cases
        Artist bad = new Artist(" ", null, 2027);
        check("Unknown artist", bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2030));
        Song badSong = new Song(null, null, 3601);
        check("Missing title and artist", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist"));
        check("Unknown duration", badSong.getSeconds() == 0 && badSong.duration().equals("-:--"));
        check("Default playlist name", empty.getName().equals("New playlist"));
        check("Reject null and duplicate", !p.add(null) && !p.add(y) && p.getCount() == 2);
        check("Invalid indices", p.get(-1) == null && p.remove(2) == null && !p.moveUp(2) && p.getCount() == 2);

        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}
