package exercises.exercise3.patterns.iterator;

import java.util.NoSuchElementException;
import java.util.Random;

/** Traverses one song collection in different ways: by genre and in random order. */
public final class IteratorDemo {

    private IteratorDemo() {
    }

    public static void run() {
        SongCollection songs = new SongCollection(6);
        songs.addSong(new Song("Rock Anthem", Genre.ROCK));
        songs.addSong(new Song("Quiet Road", Genre.POP));
        songs.addSong(new Song("Blue Note", Genre.JAZZ));
        songs.addSong(new Song("Guitar Solo", Genre.ROCK));
        songs.addSong(new Song("City Lights", Genre.POP));

        for (Genre genre : Genre.values()) {
            play(genre + ":", songs.createGenreIterator(genre));
        }
        play("SHUFFLE:", songs.createShuffleIterator());
    }

    // The client works only with SongIterator - it knows neither the storage nor the traversal order.
    private static void play(String title, SongIterator iterator) {
        System.out.println(title);
        while (iterator.hasNext()) System.out.println("  " + iterator.next());
    }

    private enum Genre { ROCK, POP, JAZZ }
    private record Song(String name, Genre genre) {
        public String toString() { return name + " (" + genre + ")"; }
    }

    private interface SongIterator {
        boolean hasNext();
        Song next();
    }

    private static final class SongCollection {
        private final Song[] songs;
        private int count;

        private SongCollection(int capacity) { songs = new Song[capacity]; }
        void addSong(Song song) {
            if (count == songs.length) throw new IllegalStateException("Song collection is full");
            songs[count++] = song;
        }
        SongIterator createGenreIterator(Genre genre) { return new GenreIterator(songs, count, genre); }
        SongIterator createShuffleIterator() { return new ShuffleIterator(songs, count); }
    }

    private static final class GenreIterator implements SongIterator {
        private final Song[] songs;
        private final int count;
        private final Genre genre;
        private int index;

        private GenreIterator(Song[] songs, int count, Genre genre) {
            this.songs = songs;
            this.count = count;
            this.genre = genre;
        }

        public boolean hasNext() {
            while (index < count && songs[index].genre() != genre) index++;
            return index < count;
        }

        public Song next() {
            if (!hasNext()) throw new NoSuchElementException();
            return songs[index++];
        }
    }

    private static final class ShuffleIterator implements SongIterator {
        private final Song[] songs;
        private final int[] order;
        private int position;

        private ShuffleIterator(Song[] songs, int count) {
            this.songs = songs;
            this.order = new int[count];
            for (int i = 0; i < count; i++) order[i] = i;
            Random random = new Random(42); // fixed seed keeps the demo output repeatable
            for (int i = count - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                int tmp = order[i];
                order[i] = order[j];
                order[j] = tmp;
            }
        }

        public boolean hasNext() { return position < order.length; }

        public Song next() {
            if (!hasNext()) throw new NoSuchElementException();
            return songs[order[position++]];
        }
    }
}
