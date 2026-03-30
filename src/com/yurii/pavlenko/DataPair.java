package com.yurii.pavlenko;

/**
 * A universal container for a pair of elements of the same type.
 * @param <T> the type of elements in this pair
 */
public class DataPair<T> {
    // Private fields of the same generic type T
    private T firstElement;
    private T secondElement;

    /**
     * Constructs a new DataPair with the specified elements.
     * @param first the first element of the pair
     * @param second the second element of the pair
     */
    public DataPair(T first, T second) {
        this.firstElement = first;
        this.secondElement = second;
    }

    /**
     * @return the first element of the pair
     */
    public T getFirst() {
        return firstElement;
    }

    /**
     * @return the second element of the pair
     */
    public T getSecond() {
        return secondElement;
    }
}