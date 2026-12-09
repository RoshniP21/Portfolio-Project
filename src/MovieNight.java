/**
 * Use case 2: a small class that uses two Watchlists inside it. One list has
 * the titles we still want to watch, and the other has the titles we have
 * already watched.
 */
public class MovieNight {

    /**
     * Titles we still want to watch.
     */
    private Watchlist toWatch;

    /**
     * Titles we already watched.
     */
    private Watchlist watched;

    /**
     * Makes a new movie night with both lists empty.
     */
    public MovieNight() {
        this.toWatch = new Watchlist1L();
        this.watched = new Watchlist1L();
    }

    /**
     * Adds a title to the "to watch" list. It is skipped if the title is
     * already planned or already watched.
     *
     * @param title
     *            the movie or show to add
     * @return true if the title was added, false if it was skipped
     */
    public boolean plan(String title) {
        boolean added = false;
        if (!this.toWatch.contains(title) && !this.watched.contains(title)) {
            this.toWatch.add(title);
            added = true;
        }
        return added;
    }

    /**
     * Picks a title to watch and moves it to the "watched" list.
     *
     * @return the title we picked
     */
    public String watchNext() {
        assert this.toWatch.size() > 0 : "Violation of: something to watch";
        String title = this.toWatch.removeAny();
        this.watched.add(title);
        return title;
    }

    /**
     * Tells how many titles are left to watch.
     *
     * @return the number of titles left
     */
    public int remaining() {
        return this.toWatch.size();
    }

    /**
     * Checks if we already watched a title.
     *
     * @param title
     *            the title to look for
     * @return true if we watched it, false if not
     */
    public boolean hasWatched(String title) {
        return this.watched.contains(title);
    }

    /**
     * Runs a small demo.
     *
     * @param args
     *            not used
     */
    public static void main(String[] args) {
        MovieNight night = new MovieNight();
        night.plan("Inception");
        night.plan("Coco");
        System.out.println("Add Coco again? " + night.plan("Coco"));

        String first = night.watchNext();
        System.out.println("Watched: " + first);
        System.out.println("Have we watched it? " + night.hasWatched(first));
        System.out.println("Add it again? " + night.plan(first));
        System.out.println("Left to watch: " + night.remaining());
    }
}
