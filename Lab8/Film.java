package Lab8;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


public class Film {

    private String title;
    private Set<Actor> actors = new HashSet<>();

    public String getTitle() {
        return title;
    }
    public Set<Actor> getActors() {
        return actors;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Film film)) return false;
        return Objects.equals(title, film.title);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(title);
    }

    public Film(String title) {
        this.title = title;
    }
    public void addActor (Actor actor) {
        actors.add(actor);
        actor.addFilm(this);
    }
}
