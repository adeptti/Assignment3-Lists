package lists;

/**
 * Node for a singly linked list.
 *
 * @param <T> the type of data stored in the node
 */
public class SLNode<T>{
    // The data stored in this node.
    T data;

    // Reference to the next node in the list.
    SLNode<T> next;

    /**
     * Creates a node with data and no next node.
     *
     * @param data the data to store
     */
    public SLNode(T data){
        this.data = data;
        this.next = null;
    }

    /**
     * Creates a node with data and a specific next node.
     *
     * @param data the data to store
     * @param next the next node in the list
     */
    public SLNode(T data, SLNode<T> next){
        this.data = data;
        this.next = next;
    }
}
