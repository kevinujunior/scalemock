import java.util.Scanner;

public class ConsoleIO implements GameIO {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public Point readMove(Player player) {
        System.out.println(player.getName() + ", pick your turn (row column)");
        return new Point(readInt(), readInt());
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number");
            scanner.next();   // discard the bad token
        }
        return scanner.nextInt();
    }

    @Override
    public void showInvalidMove(Player player) {
        System.out.println("Invalid input, please try again");
    }

    @Override
    public void showWinner(Player player) {
        System.out.println(player.getName() + " is winner");
    }

    @Override
    public void showDraw() {
        System.out.println("Game was draw");
    }

    @Override
    public void showBoard(Board board) {
        int size = board.getSize();

        System.out.print("   ");
        for (int j = 0; j < size; j++) System.out.print(" " + j);
        System.out.println();

        for (int i = 0; i < size; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < size; j++) {
                char c = board.getSymbolAt(i, j);
                System.out.print(" " + (c == '\0' ? '.' : c));
            }
            System.out.println();
        }
    }
}