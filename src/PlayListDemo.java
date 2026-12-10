import components.playlist.PlayList;
import components.playlist.PlayList1L;
import components.playlist.Song;

/**
 * Use case 1: making and editing a Drake playlist
 */
public final class PlayListDemo {

    /**
     * Private constructor so this class can't be made
     */
    private PlayListDemo() {
    }

    /**
     * Main method
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {
        PlayList myPlaylist = new PlayList1L();
        myPlaylist.addToBottom(new Song("God's Plan", "Drake", 198));
        myPlaylist.addToBottom(new Song("Hotline Bling", "Drake", 267));
        myPlaylist.addToBottom(new Song("One Dance", "Drake", 174));
        System.out.println("My playlist: " + myPlaylist);

        // friend wants to add a new song
        myPlaylist.addSong(new Song("Nice For What", "Drake", 210), 0);
        System.out.println("After adding: " + myPlaylist);

        myPlaylist.skip();
        System.out.println("After skipping: " + myPlaylist);

        Song removed = myPlaylist.removeSong(1);
        System.out.println("Removed " + removed.name);
        System.out.println("Final playlist: " + myPlaylist);
    }

}
