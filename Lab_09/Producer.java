
public class Producer extends Thread {

    private final int producerId;
    private final RingBuffer<String> buffer;

    public Producer(int producerId, RingBuffer<String> buffer) {

        this.producerId = producerId;
        this.buffer = buffer;

        setName("Producer-" + producerId);
        setDaemon(true);
    }

    @Override
    public void run() {

        int messageNumber = 1;

        try {
            while (!isInterrupted()) {

                String message = "Потік № " + producerId
                        + " згенерував повідомлення "
                        + messageNumber;

                buffer.put(message);

                messageNumber++;
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
