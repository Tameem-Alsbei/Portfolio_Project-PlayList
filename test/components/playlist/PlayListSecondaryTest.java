package components.playlist;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for the secondary methods of PlayList.
 */
public class PlayListSecondaryTest {

    private Song songA = new Song("Song A", "Artist A", 120);
    private Song songB = new Song("Song B", "Artist B", 200);
    private Song songC = new Song("Song C", "Artist C", 90);

    /**
     * Makes a playlist of A, B, C.
     *
     * @return the playlist
     */
    private PlayList makeList() {
        PlayList list = new PlayList1L();
        list.addToBottom(this.songA);
        list.addToBottom(this.songB);
        list.addToBottom(this.songC);
        return list;
    }

    @Test
    public void testAddSongTop() {
        PlayList list = this.makeList();
        Song newSong = new Song("New", "Someone", 150);
        list.addSong(newSong, 0);
        assertEquals("<(New, Someone, 150), (Song A, Artist A, 120), "
                + "(Song B, Artist B, 200), (Song C, Artist C, 90)>",
                list.toString());
    }

    @Test
    public void testAddSongMiddle() {
        PlayList list = this.makeList();
        Song newSong = new Song("New", "Someone", 150);
        list.addSong(newSong, 2);
        assertEquals("<(Song A, Artist A, 120), (Song B, Artist B, 200), "
                + "(New, Someone, 150), (Song C, Artist C, 90)>",
                list.toString());
    }

    @Test
    public void testRemoveSongTop() {
        PlayList list = this.makeList();
        assertEquals(this.songA, list.removeSong(0));
        assertEquals(2, list.length());
    }

    @Test
    public void testRemoveSongLast() {
        PlayList list = this.makeList();
        assertEquals(this.songC, list.removeSong(2));
        assertEquals("<(Song A, Artist A, 120), (Song B, Artist B, 200)>",
                list.toString());
    }

    @Test
    public void testSkip() {
        PlayList list = this.makeList();
        list.skip();
        assertEquals("<(Song B, Artist B, 200), (Song C, Artist C, 90), "
                + "(Song A, Artist A, 120)>", list.toString());
    }

    @Test
    public void testEqualsTrue() {
        assertTrue(this.makeList().equals(this.makeList()));
    }

    @Test
    public void testEqualsFalse() {
        PlayList list = this.makeList();
        PlayList other = this.makeList();
        other.skip();
        assertFalse(list.equals(other));
    }

    @Test
    public void testHashCode() {
        assertEquals(this.makeList().hashCode(), this.makeList().hashCode());
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("<>", new PlayList1L().toString());
    }

    @Test
    public void testToString() {
        assertEquals("<(Song A, Artist A, 120), (Song B, Artist B, 200), "
                + "(Song C, Artist C, 90)>", this.makeList().toString());
    }

}
