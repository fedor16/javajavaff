public final class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    public T get(T alternative) {
        if (value == null) {
            return alternative;
        }
        return value;
    }

    public String toString() {
        return "Хранилище: " + value;
    }
}
