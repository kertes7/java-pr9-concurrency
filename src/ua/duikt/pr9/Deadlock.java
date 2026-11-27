package ua.duikt.pr9;

/**
 * Дослід 2. Два потоки одночасно переносять трек між двома плейлистами в протилежних напрямках.
 * Запуск: java ua.duikt.pr9.Deadlock        — взаємне блокування (програма зависає)
 *         java ua.duikt.pr9.Deadlock fixed  — монітори захоплюються в порядку зростання id
 */
public class Deadlock {

    /** Наївне перенесення: спочатку монітор джерела, потім — приймача. */
    static void transfer(Playlist from, Playlist to) throws InterruptedException {
        synchronized (from) {
            Thread.sleep(50);
            synchronized (to) {
                from.tracks--;
                to.tracks++;
            }
        }
    }

    /** Виправлене перенесення: монітори завжди в порядку зростання id. */
    static void transferOrdered(Playlist from, Playlist to) throws InterruptedException {
        Playlist first = from.id < to.id ? from : to;
        Playlist second = from.id < to.id ? to : from;
        synchronized (first) {
            Thread.sleep(50);
            synchronized (second) {
                from.tracks--;
                to.tracks++;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        boolean fixed = args.length > 0 && args[0].equals("fixed");
        Playlist a = new Playlist(1, 10);
        Playlist b = new Playlist(2, 10);
        Thread t1 = new Thread(() -> run(a, b, fixed), "Thread-0");
        Thread t2 = new Thread(() -> run(b, a, fixed), "Thread-1");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Завершено: " + a + ", " + b);
    }

    private static void run(Playlist from, Playlist to, boolean fixed) {
        try {
            if (fixed) transferOrdered(from, to); else transfer(from, to);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
