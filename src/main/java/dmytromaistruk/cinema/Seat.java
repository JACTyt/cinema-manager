package dmytromaistruk.cinema;

public class Seat {
    private final SeatType seatType;
    private boolean isBought;

    public Seat(boolean isBought, SeatType seatType) {
        this.isBought = false;
        this.seatType = seatType;
    }

    public boolean isBought() {
        return isBought;
    }

    public void setBought(boolean bought) {
        isBought = bought;
    }

    public SeatType getSeatType() {
        return seatType;
    }
}

