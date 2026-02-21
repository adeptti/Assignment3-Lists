package lists;

/**
 * Node for a singly linked list that stores Song objects.
 */
public class SLNodeSong{
    // The Song stored in this node.
    Song data;

    // Link to the next node.
    SLNodeSong next;

    /**
     * Creates a node with a song and no next node.
     *
     * @param data the Song to store
     */
    public SLNodeSong(Song data){
        this.data = data;
        this.next = null;
    }

    /**
     * Creates a node with a song and a next node.
     *
     * @param data the Song to store
     * @param next the next node in the list
     */
    public SLNodeSong(Song data, SLNodeSong next){
        this.data = data;
        this.next = next;
    }
}
