package lists;

/**
 * Simple testing class to exercise AListSong, SLListSong, and DLListSong.
 * This is the optional extra credit tester mentioned in the assignment.
 */
public class TestLists{
    public static void main(String[] args){
        runAListTests();
        runSLListTests();
        runDLListTests();
    }

    private static void runAListTests(){
        System.out.println("=== AListSong Tests ===");

        AListSong songs = new AListSong();
        System.out.println("Empty list:");
        System.out.println(songs);

        // Extra credit songs requested in the prompt.
        Song safety = new Song("safety (interlude)", "Destroy Lonely", 5.27);
        Song iKnowYou = new Song("I Know You", "Faye Webster", 3.41);
        Song solo = new Song("Solo", "Future", 4.28);

        songs.addy(safety);
        songs.addy(iKnowYou);
        songs.addy(solo);

        System.out.println("\nAfter adding 3 songs:");
        System.out.println(songs);

        songs.removy(1);
        System.out.println("\nAfter removy(1):");
        System.out.println(songs);
        System.out.println();
    }

    private static void runSLListTests(){
        System.out.println("=== SLListSong Tests ===");

        SLListSong songs = new SLListSong();
        System.out.println("Empty list:");
        System.out.println(songs);

        // Extra credit songs requested in the prompt.
        Song safety = new Song("safety (interlude)", "Destroy Lonely", 2.05);
        Song iKnowYou = new Song("I Know You", "Faye Webster", 3.19);
        Song solo = new Song("Solo", "Future", 4.20);

        songs.addy(safety);
        songs.addy(iKnowYou);
        songs.addy(solo);

        System.out.println("\nAfter adding 3 songs:");
        System.out.println(songs);

        songs.removy(1);
        System.out.println("\nAfter removy(1):");
        System.out.println(songs);
        System.out.println();
    }

    private static void runDLListTests(){
        System.out.println("=== DLListSong Tests ===");

        DLListSong songs = new DLListSong();
        System.out.println("Empty list:");
        System.out.println(songs);

        // Extra credit songs requested in the prompt.
        Song safety = new Song("safety (interlude)", "Destroy Lonely", 2.05);
        Song iKnowYou = new Song("I Know You", "Faye Webster", 3.19);
        Song solo = new Song("Solo", "Future", 4.20);

        songs.addy(safety);
        songs.addy(iKnowYou);
        songs.addy(solo);

        System.out.println("\nAfter adding 3 songs:");
        System.out.println(songs);

        songs.removy(1);
        System.out.println("\nAfter removy(1):");
        System.out.println(songs);
        System.out.println();
    }
}
