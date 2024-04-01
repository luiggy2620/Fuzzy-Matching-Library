package com.intuit.fuzzymatcher.util.file_readers;
/**
 * This class will store the data of a text file.
 */
public class FileData<T> {

    protected T[] data;

    /**
     * This is the getter method to get the data information.
     *
     * @return the data information
     */
    public T[] getData() {
        return data;
    }

    /**
     * This is the setter method for the data.
     *
     * @param data is the new data for the file.
     */
    public void setData(T[] data) {
        this.data = data;
    }
}
