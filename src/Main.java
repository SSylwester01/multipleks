public class Main {
    public static void main(String[] args) {

        Cinema cinema = new Cinema("Super Tarasy", "ul. Akademicka 5");

        Hall hall = new Hall("Sala 1", 50);
        cinema.addHall(hall);

        Movie movie = new Movie("James Bond");
        cinema.addMovie(movie);

        Screening screening = new Screening(movie, hall);
        cinema.addScreening(screening);

        cinema.printProgramme();

        screening.reserveSeats("H1", "H2", "H3");

        Customer customer = new Customer("Jan Kowalski");
        screening.reserveSeats(customer, "H10", "H11");

        customer.printTickets();
    }
}
