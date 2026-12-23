public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist kai = new Artist("Kai", "indie", 2022);
        System.out.println(aru);
        System.out.println(kai);
        System.out.println("Invalid artist: " + new Artist(" ", null, 1899));
        System.out.println("Invalid song: " + new Song(null, null, -5));

        Song shared = new Song("Maksat", aru, 185);
        Song city = new Song("City Lights", aru, 210);
        Song coast = new Song("Caspian Coast", kai, 164);
        Song dawn = new Song("Dawn", kai, 122);

        Playlist day = new Playlist("Day", 5);
        day.add(city);
        day.add(shared);
        day.add(coast);
        Playlist night = new Playlist("Night", 3);
        night.add(shared);
        night.add(dawn);

        day.playAll();
        day.playAll();
        night.playAll();
        shared.like();
        shared.like();
        dawn.like();

        System.out.println();
        day.printReport();
        night.printReport();
        System.out.println("\nSame object: " + (day.get(1) == night.get(0)));
        System.out.println("Maksat plays in Day: " + day.get(1).getPlays()
                + ", in Night: " + night.get(0).getPlays());
        System.out.println("Most played in Day: " + day.mostPlayed().getTitle());

        day.moveUp(1);
        System.out.println("\nMoved Maksat up. Removed: " + day.remove(1).getTitle());
        day.printReport();

        Song[] copy = day.getSongs();
        copy[0] = null;
        System.out.println("After clearing copy[0], Day still starts with "
                + day.get(0).getTitle());
    }
}
