package com.intuit.fuzzymatcher.util.file_readers;
/**
 * This interface was implemented by classes that can read text files to get their data.
 */
public interface FileReadable<T> {

    /**
     * This method reads the text files and returns the data.
     *
     * @return file data.
     */
    public T[] read();

}

