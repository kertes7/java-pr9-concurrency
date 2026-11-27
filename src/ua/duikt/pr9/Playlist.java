package ua.duikt.pr9;

/** Плейлист: id і кількість треків (варіант 0). */
public class Playlist {
    final int id;
    int tracks;

    public Playlist(int id, int tracks) {
        this.id = id;
        this.tracks = tracks;
    }

    @Override
    public String toString() {
        return "Playlist#" + id + "(" + tracks + " треків)";
    }
}
