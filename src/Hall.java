public class Hall {
    String name;
    Seat[] seats;

    Hall(String name, int seatCount) {
        this.name = name;
        seats = new Seat[seatCount];
        for (int i = 0; i < seatCount; i++) {
            seats[i] = new Seat("H" + (i + 1));
        }
    }

    Seat getSeat(String number) {
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].number.equals(number)) {
                return seats[i];
            }
        }
        return null;
    }
}
