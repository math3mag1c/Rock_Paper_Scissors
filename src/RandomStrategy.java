import java.util.Random;

public class RandomStrategy implements Strategy {
    /**
     * makes the method getMove specifically for the RandomStrategy strategy
     * @param playerMove
     * @return the cpu's move based on the RandomStrategy strategy
     */
    @Override
    public String getMove(String playerMove) {
        Random rand = new Random();
        String [] options = {"Rock", "Paper", "Scissors"};
        return options[rand.nextInt(3)];
    }
}
