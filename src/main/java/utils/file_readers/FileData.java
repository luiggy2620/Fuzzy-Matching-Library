package utils.file_readers;

public class FileData<T> {

    protected T[] data;

    public T[] getData() {
        return data;
    }

    public void setData(T[] data) {
        this.data = data;
    }
}
