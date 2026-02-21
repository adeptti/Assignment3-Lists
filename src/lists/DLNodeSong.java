package lists;

/**
 * Node for a doubly linked list that stores Song objects.
 */
public class DLNodeSong{
    // The Song stored in this node.
    Song data;

    // Link to the next node.
    DLNodeSong next;

    // Link to the previous node.
    DLNodeSong prev;

    /**
     * Creates a node with a song and no links.
     *
     * @param data the Song to store
     */
    public DLNodeSong(Song data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    /**
     * Creates a node with a song and links to neighbors.
     *
     * @param data the Song to store
     * @param prev the previous node
     * @param next the next node
     */
    public DLNodeSong(Song data, DLNodeSong prev, DLNodeSong next){
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}
