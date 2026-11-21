package Lab7;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class MovieDataBase {
    private Set<Film> films = new TreeSet<>(new FilmTitleComparator());
    private Set<Actor> actors = new TreeSet<>();

    public void addFilm(Film film) {
        films.add(film);
    }

    public void addActor(Actor actor) {
        actors.add(actor);
    }


    public boolean isActorWithoutFilm() {
        for (Actor actor : actors) {
            if (actor.getFilms().isEmpty()) {
                return true;
            }
        }
        return false;
    }
    public Set<Actor> getActorWithoutFilm() {
        Set<Actor> result = new TreeSet<>();
        for (Actor actor : actors) {
            if (actor.getFilms().isEmpty() ) {
                result.add(actor);
            }
        }
        return result;
    }
    public Set<Actor> getCoActors(Actor target) {
        Set<Actor> result = new TreeSet<>();

        Iterator filmIt = target.getFilms().iterator();
        while (filmIt.hasNext()) {
            Film film = (Film) filmIt.next();

            Iterator actorIt = film.getActors().iterator();
            while (actorIt.hasNext()) {
                Actor other = (Actor) actorIt.next();

                if (other != target ) {
                    result.add(other);
                }
            }
        }
        return result;
    }
    public Film getFilmWithMostActors () {
        Film best = null;
        Iterator <Film> it = films.iterator();
        while (it.hasNext()) {
            Film film = it.next();
            if (best == null || film.getActors().size() > best.getActors().size()) {
                best = film;
            }
        }
        return best;
    }
}
