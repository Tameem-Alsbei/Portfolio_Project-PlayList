package components.playlist;

/**
 * Secondary methods for PlayList, written using only kernel methods.
 */
public abstract class PlayListSecondary implements PlayList {

    @Override
    public void addSong(Song song, int pos) {
        int size = this.length();
        // move the songs before pos to the bottom
        for (int i = 0; i < pos; i++) {
            this.addToBottom(this.removeTop());
        }
        this.addToBottom(song);
        // move the rest around so the order is back to normal
        for (int i = 0; i < size - pos; i++) {
            this.addToBottom(this.removeTop());
        }
    }

    @Override
    public Song removeSong(int pos) {
        int size = this.length();
        for (int i = 0; i < pos; i++) {
            this.addToBottom(this.removeTop());
        }
        Song removed = this.removeTop();
        for (int i = 0; i < size - pos - 1; i++) {
            this.addToBottom(this.removeTop());
        }
        return removed;
    }

    @Override
    public void skip() {
        this.addToBottom(this.removeTop());
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PlayList)) {
            return false;
        }
        PlayList other = (PlayList) obj;
        if (this.length() != other.length()) {
            return false;
        }
        boolean same = true;
        for (int i = 0; i < this.length(); i++) {
            Song mine = this.removeTop();
            Song theirs = other.removeTop();
            if (!mine.name.equals(theirs.name)
                    || !mine.artist.equals(theirs.artist)
                    || mine.duration != theirs.duration) {
                same = false;
            }
            this.addToBottom(mine);
            other.addToBottom(theirs);
        }
        return same;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        for (int i = 0; i < this.length(); i++) {
            Song song = this.removeTop();
            hash = hash * 31 + song.name.hashCode() + song.duration;
            this.addToBottom(song);
        }
        return hash;
    }

    @Override
    public String toString() {
        String result = "<";
        for (int i = 0; i < this.length(); i++) {
            Song song = this.removeTop();
            if (i > 0) {
                result += ", ";
            }
            result += "(" + song.name + ", " + song.artist + ", "
                    + song.duration + ")";
            this.addToBottom(song);
        }
        return result + ">";
    }

}
