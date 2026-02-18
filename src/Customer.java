public class Customer {
    String name;
    Ticket[] tickets = new Ticket[10];
    int count = 0;

    Customer(String name) {
        this.name = name;
    }

    void addTicket(Ticket ticket) {
        tickets[count] = ticket;
        count++;
    }

    void printTickets() {
        for (int i = 0; i < count; i++) {
            System.out.println(
                    tickets[i].screening.movie.title +
                            " seat " +
                            tickets[i].seat.number
            );
        }
    }
}

