package lists;

import java.util.Locale;

/**
 * Represents a single song with a title, artist, and length.
 * This is a simple data class used by the list implementations.
 */
public class Song{
    // Song title
    private final String title;

    // Artist name
    private final String artist;

    // Length in minutes
    private final double length;

    /**
     * Builds a Song with the given details.
     *
     * @param title  the name of the song
     * @param artist the performer or group
     * @param length the duration in minutes
     */
    public Song(String title, String artist, double length){
        this.title = title;
        this.artist = artist;
        this.length = length;
    }

    /**
     * @return the song title
     */
    public String getTitle(){
        return title;
    }

    /**
     * @return the artist name
     */
    public String getArtist(){
        return artist;
    }

    /**
     * @return the song length in minutes
     */
    public double getLength(){
        return length;
    }

    /**
     * Returns the string format required by the assignment examples.
     * Example:
     *{ songName: Coral Crown, artist: Darren Korb, length: 4.07 }
     */
    @Override
    public String toString(){
        // Use a fixed two-decimal format to match example output like 4.00.
        String formattedLength = String.format(Locale.US, "%.2f", length);
        return "{ songName: " + title + ", artist: " + artist + ", length: " + formattedLength + " }";
    }
}
