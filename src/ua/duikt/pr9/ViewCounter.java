package ua.duikt.pr9;

/** Лічильник переглядів серії (варіант 0). */
public class ViewCounter {
    private int views;

    /** Без синхронізації: views++ = читання + додавання + запис, потоки гублять оновлення. */
    public void add() {
        views++;
    }

    /** Та сама операція під монітором об'єкта — виконується атомарно відносно інших потоків. */
    public synchronized void addSync() {
        views++;
    }

    public int get() {
        return views;
    }
}
