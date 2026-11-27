# ПР9 — Багатопотоковість: гонитва і взаємне блокування потоків (Java 21, варіант 0)

- `LostUpdates` — 4 потоки × 100 000 збільшень лічильника переглядів серії: без синхронізації оновлення губляться, з `synchronized` — завжди 400 000.
- `Deadlock` — два потоки переносять трек між двома плейлистами в протилежних напрямках: взаємне блокування (дамп `outputs/jstack_Deadlock.txt`); з аргументом `fixed` монітори захоплюються в порядку зростання id і програма завершується.

```
javac -encoding UTF-8 -d out src/ua/duikt/pr9/*.java
java -cp out ua.duikt.pr9.LostUpdates [sync]
java -cp out ua.duikt.pr9.Deadlock [fixed]
```
