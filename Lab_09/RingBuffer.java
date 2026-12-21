
public class RingBuffer<T> {

    private final Object[] buffer;

    private int head = 0;
    private int tail = 0;

    public RingBuffer(int capacity) {

        if (capacity <= 0 || capacity == Integer.MAX_VALUE) {
            throw new IllegalArgumentException(
                    "Invalid buffer capacity");
        }

        buffer = new Object[capacity + 1];
    }

    public synchronized void put(T item)
            throws InterruptedException {

        while (isFull()) {
            wait();
        }

        buffer[tail] = item;

        tail = (tail + 1) % buffer.length;

        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T take()
            throws InterruptedException {

        while (isEmpty()) {
            wait();
        }

        T item = (T) buffer[head];

        buffer[head] = null;

        head = (head + 1) % buffer.length;

        notifyAll();

        return item;
    }

    public synchronized boolean isEmpty() {
        return head == tail;
    }

    public synchronized boolean isFull() {
        return (tail + 1) % buffer.length == head;
    }

    public synchronized int size() {
        return (tail - head + buffer.length) % buffer.length;
    }

    public int capacity() {
        return buffer.length - 1;
    }
}
