class Movie {
    String name;
    int seats = 5;

    Movie(String name) {
        this.name = name;
    }

    void book() {
        if (seats > 0) seats--;
    }
}

public class MovieApp {
    public static void main(String[] args) {
        Movie m = new Movie("Avatar");
        m.book();
        System.out.println("Seats left: " + m.seats);
    }
}
