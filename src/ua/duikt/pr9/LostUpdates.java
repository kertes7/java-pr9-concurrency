package ua.duikt.pr9;

/**
 * Дослід 1. N = 4 потоки, кожен M = 100 000 разів збільшує спільний лічильник.
 * Запуск: java ua.duikt.pr9.LostUpdates [sync]
 */
public class LostUpdates {
    static final int N = 4;
    static final int M = 100_000;

    public static void main(String[] args) throws InterruptedException {
        boolean sync = args.length > 0 && args[0].equals("sync");
        ViewCounter counter = new ViewCounter();
        Thread[] threads = new Thread[N];
        for (int i = 0; i < N; i++) {
            threads[i] = new Thread(() -> {
                for (int k = 0; k < M; k++) {
                    if (sync) counter.addSync(); else counter.add();
                }
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        System.out.printf("%s: %d / %d%n", sync ? "synchronized" : "без синхронізації", counter.get(), N * M);
    }
}
