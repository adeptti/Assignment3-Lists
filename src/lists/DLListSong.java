package lists;

/**
 * Doubly linked list implementation that stores Song objects.
 */
public class DLListSong{
    // Reference to the first node in the list.
    private DLNodeSong head;

    // Reference to the last node in the list.
    private DLNodeSong tail;

    // Number of nodes currently in the list.
    private int size;

    /**
     * Creates an empty list (head and tail start as null).
     */
    public DLListSong(){
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Adds a new node with the given Song to the end of the list.
     *
     * @param song the Song to add
     */
    public void addy(Song song){
        DLNodeSong newNode = new DLNodeSong(song);

        if (head == null){
            // Empty list: new node becomes both head and tail.
            head = newNode;
            tail = newNode;
        } else{
            // Non-empty list: attach after tail and update links.
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    /**
     * Removes the Song at the given position.
     * If the position is invalid, the method does nothing.
     *
     * @param pos the index to remove (0-based)
     */
    public void removy(int pos){
        if (pos < 0 || pos >= size){
            return;
        }

        if (pos == 0){
            // Removing the head is a special case.
            head = head.next;
            if (head != null){
                head.prev = null;
            } else{
                // List became empty, so tail should also be null.
                tail = null;
            }
            size--;
            return;
        }

        // Walk to the node at position pos.
        DLNodeSong current = head;
        for (int i = 0; i < pos; i++){
            current = current.next;
        }

        // Re-link neighbors around the current node.
        if (current.prev != null){
            current.prev.next = current.next;
        }
        if (current.next != null){
            current.next.prev = current.prev;
        }

        // If we removed the tail, update it.
        if (current == tail){
            tail = current.prev;
        }

        size--;
    }

    /**
     * @return the number of songs currently in the list
     */
    public int size(){
        return size;
    }

    /**
     * Returns a multi-line string where each Song is on its own line.
     * If the list is empty, returns "Empty List".
     */
    @Override
    public String toString(){
        if (size == 0){
            return "Empty List";
        }

        StringBuilder builder = new StringBuilder();
        DLNodeSong current = head;
        while (current != null){
            builder.append(String.valueOf(current.data));
            if (current.next != null){
                builder.append("\n");
            }
            current = current.next;
        }
        return builder.toString();
    }
}
