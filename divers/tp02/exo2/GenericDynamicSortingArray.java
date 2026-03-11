package tp02.exo2;

import java.util.Arrays;

public class GenericDynamicSortingArray<T> {
    private int capacity;
    private int increment;
    private T[] data;

    public GenericDynamicSortingArray(int capacity, int increment) {
        this.capacity = capacity;
        this.increment = increment;
        data = (T[]) new Object[this.capacity];
    }

    public void insert(T value) {
        if (value == null) {
            return;
        }
        int nbElements = elements();
        if (nbElements == capacity) {
            growSize();
        }
        data[nbElements] = value;
        Arrays.sort(data);
    }

    public void remove(T value) {
        int nbElements = elements();
        if (nbElements > 0) {
            for (int i = 0; i < nbElements; i++) {
                if (data[i] == value) {
                    data[i] = null;
                    break;
                }
            }
            shrinkSize();
            capacity -= 1;
        }
    }

    public int elements() {
        int count = 0;

        while (count < capacity) {
            if (data[count] == null) {
                break;
            }
            count++;
        }
        return count;
    }

    public int getCapacity() {
        return capacity;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements(); i++) {
            sb.append(data[i]);
            sb.append(" ");
        }
        return sb.toString();
    }

    private void growSize() {
        T[] newData = null;
        int nbElements = elements();

        if (nbElements == capacity) {
            newData = (T[]) new Object[capacity + increment];
            if (capacity >= 0) System.arraycopy(data, 0, newData, 0, capacity);
        }
        capacity = capacity + increment;
        data = newData;
    }

    private void shrinkSize() {
        T[] newData;
        int count = elements();

        if (count > 0) {
            newData = (T[]) new Object[count];

            System.arraycopy(data, 0, newData, 0, count);
            capacity = count;
            data = newData;
        }
    }

}
