package lists;

/**
 * Singly linked list implementation.
 *
 * @param <T> the type of element stored in the list
 */
public class SLList<T>{
    // Reference to the first node in the list.
    private SLNode<T> head;

    // Tracks how many elements are in the list.
    private int size;

    /**
     * Creates an empty list (head starts as null).
     */
    public SLList(){
        head = null;
        size = 0;
    }

    /**
     * Adds a new node containing the given element to the end of the list.
     *
     * @param item the element to add
     */
    public void addy(T item){
        SLNode<T> newNode = new SLNode<>(item);

        if (head == null){
            // If the list is empty, the new node becomes the head.
            head = newNode;
        } else{
            // Otherwise, walk to the end and attach the new node.
            SLNode<T> current = head;
            while (current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }

        size++;
    }

    /**
     * Removes the element at the given position.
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
        SLNode<T> current = head;
        for (int i = 0; i < pos - 1; i++){
            current = current.next;
        }

        // Skip over the node at position pos.
        current.next = current.next.next;
        size--;
    }

    /**
     * @return the number of elements currently in the list
     */
    public int size(){
        return size;
    }

    /**
     * Builds a readable multi-line string of all elements.
     * Each element is on its own line. If empty, returns "Empty List".
     */
    @Override
    public String toString(){
        if (size == 0){
            return "Empty List";
        }

        StringBuilder builder = new StringBuilder();
        SLNode<T> current = head;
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
