package lists;

/**
 * Singly linked list implementation that stores Song objects.
 */
public class SLListSong{
    // Reference to the first node in the list.
    private SLNodeSong head;

    // Number of nodes currently in the list.
    private int size;

    /**
     * Creates an empty list (head starts as null).
     */
    public SLListSong(){
        head = null;
        size = 0;
    }

    /**
     * Adds a new node with the given Song to the end of the list.
     *
     * @param song the Song to add
     */
    public void addy(Song song){
        SLNodeSong newNode = new SLNodeSong(song);

        if (head == null){
            // Empty list: new node becomes the head.
            head = newNode;
        } else{
            // Non-empty list: walk to the end and attach.
            SLNodeSong current = head;
            while (current.next != null){
                current = current.next;
            }
            current.next = newNode;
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
            size--;
            return;
        }

        // Find the node right before the one we want to remove.
        SLNodeSong current = head;
        for (int i = 0; i < pos - 1; i++){
            current = current.next;
        }

        // Skip over the node at position pos.
        current.next = current.next.next;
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
        SLNodeSong current = head;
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
