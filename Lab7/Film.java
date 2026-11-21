package Lab7;

import java.util.Set;
import java.util.TreeSet;

public class Film {

    private String title;
    private Set<Actor> actors = new TreeSet<>();

    public String getTitle() {
        return title;
    }
    public Set<Actor> getActors() {
        return actors;
    }
     public Film(String title) {
        this.title = title;
    }
    public void addActor (Actor actor) {
        actors.add(actor);
        actor.addFilm(this);
    }
}
