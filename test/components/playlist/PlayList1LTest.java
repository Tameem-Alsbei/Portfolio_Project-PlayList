package components.playlist;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for the kernel and standard methods of PlayList1L.
 */
public class PlayList1LTest {

    @Test
    public void testConstructor() {
        PlayList list = new PlayList1L();
        assertEquals(0, list.length());
    }

    @Test
    public void testAddToBottom() {
        PlayList list = new PlayList1L();
        Song first = new Song("Song A", "Artist A", 120);
        Song second = new Song("Song B", "Artist B", 200);
        list.addToBottom(first);
        list.addToBottom(second);
        assertEquals(2, list.length());
        assertEquals(first, list.removeTop());
        assertEquals(second, list.removeTop());
    }

    @Test
    public void testRemoveTop() {
        PlayList list = new PlayList1L();
        Song song = new Song("Song A", "Artist A", 120);
        list.addToBottom(song);
        assertEquals(song, list.removeTop());
        assertEquals(0, list.length());
    }

    @Test
    public void testLength() {
        PlayList list = new PlayList1L();
        list.addToBottom(new Song("Song A", "Artist A", 120));
        list.addToBottom(new Song("Song B", "Artist B", 200));
        list.addToBottom(new Song("Song C", "Artist C", 90));
        assertEquals(3, list.length());
    }

    @Test
    public void testClear() {
        PlayList list = new PlayList1L();
        list.addToBottom(new Song("Song A", "Artist A", 120));
        list.clear();
        assertEquals(0, list.length());
    }

    @Test
    public void testNewInstance() {
        PlayList list = new PlayList1L();
        list.addToBottom(new Song("Song A", "Artist A", 120));
        PlayList newList = list.newInstance();
        assertEquals(0, newList.length());
        assertEquals(1, list.length());
    }

    @Test
    public void testTransferFrom() {
        PlayList list = new PlayList1L();
        PlayList source = new PlayList1L();
        Song song = new Song("Song A", "Artist A", 120);
        source.addToBottom(song);
        list.transferFrom(source);
        assertEquals(1, list.length());
        assertEquals(0, source.length());
        assertEquals(song, list.removeTop());
    }

}
