package lists;

/**
 * Node for a doubly linked list.
 *
 * @param <T> the type of data stored in the node
 */
public class DLNode<T>{
    // The data stored in this node.
    T data;

    // Reference to the next node in the list.
    DLNode<T> next;

    // Reference to the previous node in the list.
    DLNode<T> prev;

    /**
     * Creates a node with data and no links.
     *
     * @param data the data to store
     */
    public DLNode(T data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    /**
     * Creates a node with data and links to neighbors.
     *
     * @param data the data to store
     * @param prev the previous node
     * @param next the next node
     */
    public DLNode(T data, DLNode<T> prev, DLNode<T> next){
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}
