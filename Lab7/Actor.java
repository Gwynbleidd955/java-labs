package Lab7;


import java.util.Set;
import java.util.TreeSet;

public class Actor implements Comparable<Actor> {
    private String name;

    Set<Film> films = new TreeSet<>(new FilmTitleComparator());

    Set<Film> getFilms() {
        return films;
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public Actor(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Actor that) {
        return this.name.compareTo(that.name);
    }
}
