package Lab8;


import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


public class Actor {
    private String name;

    Set<Film> films = new HashSet<>();

    Set<Film> getFilms() {
        return films;
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Actor actor)) return false;
        return Objects.equals(name, actor.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public Actor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

