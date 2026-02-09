public class CheatStrategy implements Strategy {
    /**
     * makes the method getMove specifically for the CheatStrategy strategy
     * @param playerMove
     * @return the cpu's move based on the CheatStrategy strategy
     */
    @Override
    public String getMove(String playerMove) {
        String computerMove = "";
        switch (playerMove)
        {
            case "Rock":
                computerMove = "Paper";
                break;
            case "Paper":
                computerMove = "Scissors";
                break;
            case "Scissors":
                computerMove = "Rock";
                break;
        }
        return computerMove;
            }
}
