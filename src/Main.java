import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // data pool
        ArrayList<Movie> movies = new ArrayList<>();
        ArrayList<Viewer> viewers = new ArrayList<>();

        movies.add(new Movie(1, "Dune", "Sci-Fi"));
        movies.add(new Movie(2, "Avatar", "Fantasy"));
        movies.add(new Movie(1, "Dune Part 2", "Sci-Fi"));

        viewers.add(new Viewer(101, "Aruzhan", 18));
        viewers.add(new Viewer(102, "Dias", 17));
        viewers.add(new Viewer(101, "Aruzhan", 19));

        System.out.println("=== Movies ===");
        for (Movie m : movies) m.showInfo();

        System.out.println("\n=== Viewers ===");
        for (Viewer v : viewers) v.showInfo();

        System.out.println("\n=== Equals test ===");
        System.out.println("movie1 equals movie3: " + movies.get(0).equals(movies.get(2)));
        System.out.println("viewer1 equals viewer3: " + viewers.get(0).equals(viewers.get(2)));
    }
}