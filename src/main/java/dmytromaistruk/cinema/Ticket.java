package dmytromaistruk.cinema;

public class Ticket {
    private final String name;
    private final String surname;
    private final SeatType seatType;

    public Ticket(String name, String surname, SeatType seatType) {
        this.name = name;
        this.surname = surname;
        this.seatType = seatType;
    }

    public String getFullName() {
        return String.format("%s %s", name, surname);
    }
}
