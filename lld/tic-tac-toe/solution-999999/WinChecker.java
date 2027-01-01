public class WinChecker {
    public boolean isWinningMove(Board board, Point point) {
        int size = board.getSize();
        int x = point.i;
        int y = point.j;
        char symbol = board.getSymbolAt(x, y);

        boolean row = true;
        boolean col = true;
        boolean diag = (x == y);
        boolean antiDiag = (x + y == size - 1);

        for (int k = 0; k < size; k++) {
            if (board.getSymbolAt(x, k) != symbol) row = false;
            if (board.getSymbolAt(k, y) != symbol) col = false;
            if (board.getSymbolAt(k, k) != symbol) diag = false;
            if (board.getSymbolAt(k, size - 1 - k) != symbol) antiDiag = false;
        }

        return row || col || diag || antiDiag;
    }
}