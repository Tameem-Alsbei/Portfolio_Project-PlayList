package components.playlist;

/**
 * PlayListKernel with extra methods.
 */
public interface PlayList extends PlayListKernel {

    /**
     * Adds a song at a position in the playlist (0 is the top).
     *
     * @param song
     *            the song to add
     * @param pos
     *            where to put the song
     * @requires 0 <= pos <= length
     * @ensures song is at position pos in this
     */
    void addSong(Song song, int pos);

    /**
     * Removes the song at a position in the playlist (0 is the top).
     *
     * @param pos
     *            position of the song to remove
     * @return the song that was removed
     * @requires 0 <= pos < length
     * @ensures the song at pos is removed from this
     */
    Song removeSong(int pos);

    /**
     * Skips the top song by moving it to the bottom.
     *
     * @requires this is not empty
     * @ensures the top song is now at the bottom of this
     */
    void skip();

}
