package components.playlist;

/**
 * A song with a name, an artist and duration in seconds
 */
public class Song {

    /**
     * Name of the song
     */
    public String name;

    /**
     * Artist of the song
     */
    public String artist;

    /**
     * Length of the song in seconds
     */
    public int duration;

    /**
     * Makes a new song
     *
     * @param name
     *            name of the song
     * @param artist
     *            artist of the song
     * @param duration
     *            length of the song in seconds
     */
    public Song(String name, String artist, int duration) {
        this.name = name;
        this.artist = artist;
        this.duration = duration;
    }

}
