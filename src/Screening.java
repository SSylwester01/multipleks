public class Screening {
    Movie movie;
    Hall hall;

    Screening(Movie movie, Hall hall) {
        this.movie = movie;
        this.hall = hall;
    }

    void reserveSeats(String... seatNumbers) {
        for (int i = 0; i < seatNumbers.length; i++) {
            Seat seat = hall.getSeat(seatNumbers[i]);
            if (seat != null && !seat.reserved) {
                seat.reserved = true;
            }
        }
    }

    void reserveSeats(Customer customer, String... seatNumbers) {
        for (int i = 0; i < seatNumbers.length; i++) {
            Seat seat = hall.getSeat(seatNumbers[i]);
            if (seat != null && !seat.reserved) {
                seat.reserved = true;
                customer.addTicket(new Ticket(this, seat));
            }
        }
    }
}

