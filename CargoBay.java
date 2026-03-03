public class CargoBay<T> {
    private Object[] items;
    private int size;
    private int capacity;


    public CargoBay(int capacity) {
        this.capacity = capacity;
        this.items = new Object[capacity];
        this.size = 0;
    }

    public void add(Object item) {
        if (size < capacity) {
            items[size++] = item;
        } else {
            System.out.println("Отсек заполнен");
        }
    }

    public T get(int index) {
        if (index >= 0 && index < size) {
            return (T) items[index];
        }
        return null;
    }

    public int getSize(){
        return size;
    }


}