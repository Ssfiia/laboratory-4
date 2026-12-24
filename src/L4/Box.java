package L4;
public class Box<T> {
    private T item;

    public Box() { this.item = null; }

    public void put(T value) {
        if (this.item != null) {
            throw new IllegalStateException("Коробка уже заполнена");
        }
        this.item = value;
    }

    public T take() {
        T tmp = this.item;
        this.item = null;
        return tmp;
    }

    public boolean isEmpty() { return item == null; }

    @Override
    public String toString() {
        return "Box[" + (item == null ? "пусто" : item) + "]";
    }
}