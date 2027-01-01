import java.util.List;
import java.util.Optional;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final GameIO io;
    private final WinChecker winChecker = new WinChecker();

    public Game(Board board, List<Player> players, GameIO io) {
        this.board = board;
        this.players = players;
        this.io = io;
    }

    /** Returns the winner, or empty for a draw. */
    Optional<Player> play() {
        int maxMoves = board.getSize() * board.getSize();
        int moves = 0;
        int k = 0;

        while (moves < maxMoves) {
            Player player = players.get(k);
            io.showBoard(board);
            Point move = io.readMove(player);

            if (!board.pickTurn(player, move)) {
                io.showInvalidMove(player);
                continue;
            }
            if (winChecker.isWinningMove(board, move)) {
                io.showBoard(board);
                io.showWinner(player);
                return Optional.of(player);
            }
            k = (k + 1) % players.size();
            moves++;
        }

        io.showBoard(board);
        io.showDraw();
        return Optional.empty();
    }
}