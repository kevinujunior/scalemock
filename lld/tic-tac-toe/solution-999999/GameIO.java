public interface GameIO {
    Point readMove(Player player);
    void showInvalidMove(Player player);
    void showWinner(Player player);
    void showDraw();
    void showBoard(Board board);
}