
public class TransferWorker extends Thread {

    private final int workerId;

    private final RingBuffer<String> sourceBuffer;
    private final RingBuffer<String> targetBuffer;

    public TransferWorker(
            int workerId,
            RingBuffer<String> sourceBuffer,
            RingBuffer<String> targetBuffer) {

        this.workerId = workerId;
        this.sourceBuffer = sourceBuffer;
        this.targetBuffer = targetBuffer;

        setName("TransferWorker-" + workerId);
        setDaemon(true);
    }

    @Override
    public void run() {

        try {
            while (!isInterrupted()) {

                String originalMessage = sourceBuffer.take();

                String transferredMessage =
                        "Потік № " + workerId
                        + " переклав повідомлення: "
                        + originalMessage;

                targetBuffer.put(transferredMessage);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
