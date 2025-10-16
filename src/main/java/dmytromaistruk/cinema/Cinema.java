package dmytromaistruk.cinema;

import java.util.Hashtable;

import static dmytromaistruk.MainClass.input;

public class Cinema {
    public Hashtable<String, MovieRoom> rooms = new Hashtable<String, MovieRoom>();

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

    public void createNewRoom(String roomName, int rows, int columns) {
        MovieRoom room = new MovieRoom(roomName, rows, columns);
        rooms.put(roomName, room);
    }

    public void start(String roomName) {
        MovieRoom movieRoom = rooms.get(roomName);
        int cmd = 0;
        while ((cmd = WaitForCommand()) != 0) {
            switch (cmd) {
                case 1:
                    movieRoom.showRoom();
                    break;
                case 2:
                    movieRoom.buyTicket();
                    break;
                case 3:
                    movieRoom.showStatistics();
                    break;
                default:
                    System.out.println("Invalid command");
                    break;
            }
        }
    }
}