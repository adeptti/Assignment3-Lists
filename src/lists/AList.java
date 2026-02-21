package lists;

/**
 * Array-based list implementation using a resizing array.
 *
 * @param <T> the type of element stored in the list
 */
public class AList<T>{
    // Default starting capacity for the underlying array.
    private static final int DEFAULT_CAPACITY = 10;

    // The array that stores elements. We keep it as Object[] because Java
    // does not allow direct creation of a generic array.
    private Object[] data;

    // The number of elements currently stored in the list.
    private int size;

    /**
     * Creates an empty AList with the default capacity.
     */
    public AList(){
        data = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * Adds a new element to the end of the list.
     * If the array is full, it resizes first.
     *
     * @param item the element to add
     */
    public void addy(T item){
        if (size == data.length){
            resize();
        }
        data[size] = item;
        size++;
    }

    /**
     * Removes the element at the given position and shifts later elements left.
     * If the position is invalid, the method does nothing.
     *
     * @param pos the index to remove (0-based)
     */
    public void removy(int pos){
        if (pos < 0 || pos >= size){
            return;
        }

        // Shift elements to fill the gap.
        for (int i = pos; i < size - 1; i++){
            data[i] = data[i + 1];
        }

        // Clear the last element slot and reduce size.
        data[size - 1] = null;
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
        for (int i = 0; i < size; i++){
            builder.append(String.valueOf(data[i]));
            if (i < size - 1){
                builder.append("\n");
            }
        }
        return builder.toString();
    }

    /**
     * Doubles the array capacity when it is full.
     */
    private void resize(){
        int newCapacity = data.length * 2;
        Object[] newData = new Object[newCapacity];

        // Copy existing elements into the new array.
        for (int i = 0; i < size; i++){
            newData[i] = data[i];
        }

        data = newData;
    }
}
