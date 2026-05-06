public class TicTacToeUC8 {
    static boolean isHumanTurn = true;
    static boolean gameOver = false;
    public static void main(String[] args) {
        System.out.println("--- Game Started ---");
        while (!gameOver) {
            if (isHumanTurn) {
                playHumanTurn();
            } else {
                playComputerTurn();
            }
            checkGameState();
            isHumanTurn = !isHumanTurn;
        }
        System.out.println("--- Game Over ---");
    }
    private static void playHumanTurn() {
        System.out.println("Human is making a move...");
    }
    private static void playComputerTurn() {
        System.out.println("Computer is making a move...");
      
    }
    private static void checkGameState() {
      
    }
}