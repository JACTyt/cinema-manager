package dmytromaistruk;

import dmytromaistruk.cinema.Cinema;

import java.util.Scanner;

public class MainClass {
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        showBanner();
        Cinema cinema = new Cinema();

        // Create Cinema Room
        System.out.print("Enter the number of rows:\n> ");
        int rows = input.nextInt();

        System.out.print("Enter the number of seats in each row:\n> ");
        int seatsInRow = input.nextInt();
        System.out.println();

        String movieRoom = "MovieTheater";
        cinema.createNewRoom(movieRoom, rows, seatsInRow);
        cinema.start(movieRoom);

        input.close();
    }

    private static void showBanner() {
        System.out.println("\n**** Modern Cinema ***\n");
    }

}
