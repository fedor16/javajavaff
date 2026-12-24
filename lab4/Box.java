public class Box<T> {
    private T value;

    public Box() {
        value = null;
    }

    public boolean isFull() {
        return value != null;
    }

    public void put(T item) {
        if (isFull()) {
            throw new IllegalStateException("Коробка уже заполнена");
        }
        if (item == null) {
            throw new IllegalArgumentException("Нужен объект");
        }
        value = item;
    }

    public T take() {
        T item = value;
        value = null;
        return item;
    }

    public String toString() {
        if (isFull()) {
            return "Коробка: " + value;
        }
        return "Пустая коробка";
    }
}
