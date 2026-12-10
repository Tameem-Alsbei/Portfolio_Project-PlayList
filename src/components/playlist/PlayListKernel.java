package components.playlist;

import components.standard.Standard;

/**
 * Kernel methods for a playlist of songs. The top song plays next.
 */
public interface PlayListKernel extends Standard<PlayList> {

    /**
     * Adds a song to the bottom of the playlist.
     *
     * @param song
     *            the song to add
     * @ensures song is at the bottom of this
     */
    void addToBottom(Song song);

    /**
     * Removes the top song and returns it.
     *
     * @return the song that was on top
     * @requires this is not empty
     * @ensures the top song is removed from this
     */
    Song removeTop();

    /**
     * Returns how many songs are in the playlist.
     *
     * @return number of songs
     * @ensures length = number of songs in this
     */
    int length();

}
