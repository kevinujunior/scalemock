import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Start your implementation here

        Board board = new Board(3);
        Player p1 = new Player("Rohit", 'O');
        Player p2 = new Player("Mohit", 'X');

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);
        GameIO consoleIO = new ConsoleIO();
        Game game = new Game(board,players,consoleIO);
        game.play();

    }
}