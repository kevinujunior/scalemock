public class Board {
    private final int size;
    private final char[][] board;

    public Board(int size) {
        this.size = size;
        board = new char[size][size];
        init();
    }

    // start with an empty board
    private void init() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public boolean pickTurn(Player player, Point point) {
        int i = point.i;
        int j = point.j;
        if (isValid(i, j) && board[i][j] == ' ') {
            board[i][j] = player.getSymbol();
            return true;
        }
        return false;
    }

    private boolean isValid(int i, int j) {
        return i >= 0 && i < size && j >= 0 && j < size;
    }

    public int getSize() {
        return size;
    }

    public char getSymbolAt(int i, int j) {
        return board[i][j];
    }
}