package components.playlist;

import components.queue.Queue;
import components.queue.Queue1L;

/**
 * PlayList kernel implementation using a Queue of songs.
 *
 * Convention: songs is never null.
 *
 * Correspondence: the playlist is the songs in songs, front of the queue is
 * the top of the playlist.
 */
public class PlayList1L extends PlayListSecondary {

    /**
     * The songs, top song at the front.
     */
    private Queue<Song> songs;

    /**
     * Sets up an empty queue of songs.
     */
    private void createNewRep() {
        this.songs = new Queue1L<>();
    }

    /**
     * Makes an empty playlist.
     */
    public PlayList1L() {
        this.createNewRep();
    }

    @Override
    public PlayList newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(PlayList source) {
        PlayList1L other = (PlayList1L) source;
        this.songs = other.songs;
        other.createNewRep();
    }

    @Override
    public void addToBottom(Song song) {
        this.songs.enqueue(song);
    }

    @Override
    public Song removeTop() {
        return this.songs.dequeue();
    }

    @Override
    public int length() {
        return this.songs.length();
    }

}
