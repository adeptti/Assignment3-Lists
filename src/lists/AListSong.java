package lists;

/**
 * Array-based list that stores Song objects only.
 * This class mirrors the generic AList but is specialized for Song
 * to meet the assignment's non-generic requirements.
 */
public class AListSong{
    // Default starting capacity for the internal array.
    private static final int DEFAULT_CAPACITY = 10;

    // Internal array for storage. It only stores Song objects.
    private Song[] data;

    // How many Song objects are currently stored.
    private int size;

    /**
     * Creates an empty list with the default capacity.
     */
    public AListSong(){
        data = new Song[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * Adds a song to the end of the list.
     * If the array is full, it grows before inserting.
     *
     * @param song the Song to add
     */
    public void addy(Song song){
        if (size == data.length){
            resize();
        }
        data[size] = song;
        size++;
    }

    /**
     * Removes the song at the given position.
     * All songs after that position are shifted left.
     * If the position is invalid, the method does nothing.
     *
     * @param pos the index to remove (0-based)
     */
    public void removy(int pos){
        if (pos < 0 || pos >= size){
            return;
        }

        // Shift elements left to cover the removed spot.
        for (int i = pos; i < size - 1; i++){
            data[i] = data[i + 1];
        }

        // Clear the now-unused last slot and update size.
        data[size - 1] = null;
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
        for (int i = 0; i < size; i++){
            builder.append(String.valueOf(data[i]));
            if (i < size - 1){
                builder.append("\n");
            }
        }
        return builder.toString();
    }

    /**
     * Doubles the internal array size when it runs out of space.
     */
    private void resize(){
        int newCapacity = data.length * 2;
        Song[] newData = new Song[newCapacity];

        // Copy existing songs into the new, larger array.
        for (int i = 0; i < size; i++){
            newData[i] = data[i];
        }

        data = newData;
    }
}
