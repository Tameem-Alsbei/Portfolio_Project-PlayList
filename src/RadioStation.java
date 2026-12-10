import components.playlist.PlayList;
import components.playlist.PlayList1L;
import components.playlist.Song;

/**
 * Use case 2: a radio station that loops a playlist
 */
public final class RadioStation {

    /**
     * Songs the station plays
     */
    private PlayList songs;

    /**
     * Makes a station with no songs
     */
    public RadioStation() {
        this.songs = new PlayList1L();
    }

    /**
     * Adds a song to the station
     *
     * @param song
     *            the song to add
     */
    public void addSong(Song song) {
        this.songs.addToBottom(song);
    }

    /**
     * Plays songs until the given number of seconds is filled
     *
     * @param seconds
     *            how long to play for
     */
    public void play(int seconds) {
        int timePlayed = 0;
        while (timePlayed < seconds) {
            Song current = this.songs.removeTop();
            System.out.println(timePlayed + "s: " + current.name);
            timePlayed += current.duration;
            this.songs.addToBottom(current);
        }
        System.out.println("Done after " + timePlayed + " seconds");
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {
        RadioStation drakeRadio = new RadioStation();
        drakeRadio.addSong(new Song("In My Feelings", "Drake", 217));
        drakeRadio.addSong(new Song("Started From the Bottom", "Drake", 174));
        drakeRadio.addSong(new Song("Passionfruit", "Drake", 298));
        drakeRadio.play(900);
    }

}
