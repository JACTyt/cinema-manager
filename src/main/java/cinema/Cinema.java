package cinema;

import java.util.Arrays;
import java.util.Scanner;

public class Cinema {

    public static String[][] seats;
    public static Scanner input = new Scanner(System.in);

    public static void InitRoom(int rows, int seatsInRow) {
        seats = new String[rows][seatsInRow];
        for (String[] seat : seats) {
            Arrays.fill(seat, "S");
        }
    }

    public static void main(String[] args) {
        // Create Cinema
        System.out.print("Enter the number of rows:\n> ");
        int rows = input.nextInt();

        System.out.print("Enter the number of seats in each row:\n> ");
        int seatsInRow = input.nextInt();

        InitRoom(rows, seatsInRow);
        System.out.println();

        int cmd = 0;
        while ((cmd = WaitForCommand()) != 0)
        {
            switch (cmd) {
                case 1:
                    ShowRoom();
                    break;
                case 2:
                    BuyTicket();
                    break;
                case 3:
                    ShowRoomStatistics();
                    break;
                default:
                    System.out.println("Invalid command");
                    break;
            }
        }

        input.close();
        /*
        System.out.print("Total Income:\n");
        int totalIncome = CalculateTotalIncome(rows, seatsInRow);
        System.out.println("$" + totalIncome);
         */
    }

    private static void ShowRoomStatistics() {
        int boughtTickets = GetNumberOfPurchasedTickets();
        double percentage = (double) (boughtTickets * 100) / (seats.length * seats[0].length);
        percentage = Math.round(percentage * 100.0) / 100.0;
        int currentIncome = CalculateCurrentIncome();
        int totalIncome = CalculateTotalIncome();
        /*
        Number of purchased tickets: 0
Percentage: 0.00%
Current income: $0
Total income: $360
         */
        System.out.println("Number of purchased tickets: " + boughtTickets);
        System.out.println("Percentage: " + String.format("%.2f%%", percentage));
        System.out.println("Current income: $" + currentIncome);
        System.out.println("Total income: $" + totalIncome);
        System.out.println();
    }

    private static int CalculateCurrentIncome() {
        int halfRoom = seats.length / 2;
        int profit = 0;

        int ticketPrice = 10;
        for (int i = 0; i < halfRoom; i++) {
            for (int j = 0; j < seats[0].length; j++) {
                if (seats[i][j].equals("B")) {
                    profit += ticketPrice;
                }
            }
        }

        if(seats.length * seats[0].length >= 60){
            ticketPrice = 8;
        }
        for (int i = halfRoom; i < seats.length; i++) {
            for (int j = 0; j < seats[0].length; j++) {
                if (seats[i][j].equals("B")) {
                    profit += ticketPrice;
                }
            }
        }
        return profit;
    }

    private static void BuyTicket() {
        System.out.print("Enter a row number:\n> ");
        int row = input.nextInt();

        System.out.print("Enter a seat number in that row:\n> ");
        int seatNumber = input.nextInt();

        if(row > seats.length || seatNumber > seats[0].length){
            System.out.println();
            System.out.println("Wrong input!");
            System.out.println();
            BuyTicket();
            return;
        }

        if(seats[row - 1][seatNumber - 1].equals("B")){
            System.out.println();
            System.out.println("That ticket has already been purchased!");
            System.out.println();
            BuyTicket();
            return;
        }

        int halfRoom = seats.length / 2;
        int ticketPrice = 0;
        int totalSeats = seats.length * seats[0].length;
        if (totalSeats < 60) {
            ticketPrice = 10;
        } else {
            ticketPrice = row > halfRoom ? 8 : 10;
        }
        System.out.println();
        System.out.println("Ticket price: $" + ticketPrice);
        System.out.println();
        seats[row - 1][seatNumber - 1] = "B";
    }

    private static int WaitForCommand() {
        System.out.println("1. Show the seats\n" +
                "2. Buy a ticket\n" +
                "3. Statistics\n" +
                "0. Exit");
        System.out.print("> ");
        int command = input.nextInt();
        System.out.println();
        return command;
    }

    private static void ShowRoom() {
        System.out.println("Cinema:");
        PrintSeats();
        System.out.println();
    }
    private static int GetNumberOfPurchasedTickets(){
        long num = Arrays.stream(seats).flatMap(Arrays::stream) .filter(s -> s.equals("B")).count();
        return (int)num;
    }

    private static int CalculateTotalIncome() {
        int totalSeats = seats.length * seats[0].length;
        if (totalSeats < 60) {
            return totalSeats * 10;
        }
        int halfRoom = seats.length / 2;
        return (halfRoom * 10 * seats[0].length) + ((seats.length - halfRoom) * 8 * seats[0].length);
    }


    private static void PrintSeats() {

        for (int i = 0; i < seats[0].length; i++) {
            if (i == 0) {
                System.out.print("  ");
            }
            System.out.print((i + 1) + " ");
        }
        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[0].length; j++) {
                if (j == 0) {
                    System.out.print((i + 1));
                }
                System.out.print(" " + seats[i][j]);
            }
            System.out.println();
        }
    }
}