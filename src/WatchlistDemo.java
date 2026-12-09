/**
 * Use case 1: uses a Watchlist directly in main. We make two lists, combine
 * them, and then "watch" every title.
 */
public final class WatchlistDemo {

    /**
     * Private constructor so nobody makes a WatchlistDemo object.
     */
    private WatchlistDemo() {
    }

    /**
     * Runs the demo.
     *
     * @param args
     *            not used
     */
    public static void main(String[] args) {
        // My list
        Watchlist mine = new Watchlist1L();
        mine.add("Inception");
        mine.add("Parasite");
        mine.add("Spirited Away");

        // My friend's list
        Watchlist friends = new Watchlist1L();
        friends.add("Parasite");
        friends.add("Coco");

        System.out.println("My list: " + mine);
        System.out.println("Friend's list: " + friends);

        // Combine them. Parasite is on both, but only shows up once.
        mine.merge(friends);
        System.out.println("After merging: " + mine);
        System.out.println("Number of titles: " + mine.size());
        System.out.println("Friend's list empty? " + friends.isEmpty());

        // Watch everything until the list is empty
        while (!mine.isEmpty()) {
            System.out.println("Now watching: " + mine.removeAny());
        }
    }
}
