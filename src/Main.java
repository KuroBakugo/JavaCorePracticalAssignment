import Task6.BlockingQueue;

public class Main {

    public static void main(String[] args) {

        BlockingQueue<String> queue = new BlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    queue.enqueue("Задача " + i);
                    System.out.println("Добавлено: Задача " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    String task = queue.dequeue();
                    System.out.println("Обработано: " + task);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}