import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame {
    private int rockCtr = 0;
    private int paperCtr = 0;
    private int scissorsCtr = 0;
    private int playerWinCtr = 0;
    private int cpuWinCtr = 0;
    private int playerTiesCtr = 0;
    private String lastPlayerMove = "Rock";
    private Strategy strategy;


    /**
     * constructor for the RockPaperScissorsFrame, creates an instance of the RockPaperScissorsFrame
     */
    public RockPaperScissorsFrame() {
        setTitle("Rock Paper Scissors Game");
        setLayout(new BorderLayout());

        // main game
        File workingDirectory = new File(System.getProperty("user.dir"));
        JPanel mainGame = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        Dimension buttonSize = new Dimension(300, 300);

        JButton rock = new JButton("Rock");
        rock.setPreferredSize(buttonSize);
        ImageIcon rockIcon = new ImageIcon(workingDirectory.getAbsolutePath() + "/src/RockImage.png");
        rock.setIcon(rockIcon);

        JButton paper = new JButton("Paper");
        paper.setPreferredSize(buttonSize);
        ImageIcon paperIcon = new ImageIcon(workingDirectory.getAbsolutePath() + "/src/PaperImage.png");
        paper.setIcon(paperIcon);

        JButton scissors = new JButton("Scissors");
        scissors.setPreferredSize(buttonSize);
        ImageIcon scissorsIcon = new ImageIcon(workingDirectory.getAbsolutePath() + "/src/ScissorsImage.png");
        scissors.setIcon(scissorsIcon);

        this.add(mainGame, BorderLayout.CENTER);

        mainGame.add(rock);
        mainGame.add(paper);
        mainGame.add(scissors);

        // bottom container
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2));

        // stats panel (left)
        JPanel stats = new JPanel(new GridLayout(3, 2));
        JLabel playerWins = new JLabel("Player Wins: ");
        playerWins.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel cpuWins = new JLabel("CPU Wins: ");
        cpuWins.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel ties = new JLabel("Ties: ");
        ties.setFont(new Font("SansSerif", Font.BOLD, 20));

        // two columns because the average player should not be getting each result more than 99 times
        JTextField playerWinsCtr = new JTextField("0", 2);
        playerWinsCtr.setFont(new Font("SansSerif", Font.BOLD, 20));
        JTextField cpuWinsCtr = new JTextField("0", 2);
        cpuWinsCtr.setFont(new Font("SansSerif", Font.BOLD, 20));
        JTextField tiesCtr = new JTextField("0", 2);
        tiesCtr.setFont(new Font("SansSerif", Font.BOLD, 20));

        playerWinsCtr.setEditable(false);
        cpuWinsCtr.setEditable(false);
        tiesCtr.setEditable(false);

        stats.add(playerWins);
        stats.add(playerWinsCtr);
        stats.add(cpuWins);
        stats.add(cpuWinsCtr);
        stats.add(ties);
        stats.add(tiesCtr);

        bottomPanel.add(stats);

        // results panel (right)
        JTextArea textArea = new JTextArea(10, 20);
        textArea.setFont(new Font("Serif", Font.PLAIN, 20));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        bottomPanel.add(scrollPane);
        add(bottomPanel, BorderLayout.SOUTH);

        // actionListener
        ActionListener listener = new ActionListener() {
            /**
             * tracks when a button is pressed, determines who won based on the moves played, and updates the display
             * @param e the event to be processed
             */
            public void actionPerformed(ActionEvent e) {
                String userMove = e.getActionCommand();

                Random rand = new Random();
                int decisionNum = rand.nextInt(1, 101);
                String strategyName = "";

                if (decisionNum <= 10) {
                    strategy = new CheatStrategy();
                    strategyName = "Cheat";
                } else if (decisionNum <= 30) {
                    strategy = new LeastUsed();
                    strategyName = "Least Used";
                } else if (decisionNum <= 50) {
                    strategy = new MostUsed();
                    strategyName = "Most Used";
                } else if (decisionNum <= 70) {
                    strategy = new LastUsed();
                    strategyName = "Last Used";
                } else {
                    strategy = new RandomStrategy();
                    strategyName = "Random";
                }

                String cpuMove = strategy.getMove(userMove);

                String result = determineWinner(userMove, cpuMove);

                textArea.append(result + " (" + strategyName + ")\n");

                // Update the display counters
                playerWinsCtr.setText(String.valueOf(playerWinCtr));
                cpuWinsCtr.setText(String.valueOf(cpuWinCtr));
                tiesCtr.setText(String.valueOf(playerTiesCtr));

                lastPlayerMove = userMove;
                updateCounts(userMove);
            }
        };

        rock.addActionListener(listener);
        paper.addActionListener(listener);
        scissors.addActionListener(listener);


    }

    /**
     * determines the winner of a round based on the playerMove and the cpuMove and adds the results to the display accordingly
     * @param playerMove player's move
     * @param cpuMove cpu's move based on strategy
     * @return the String message of who won/tied and what moves both sides played
     */
    private String determineWinner(String playerMove, String cpuMove) {
        if (playerMove.equals(cpuMove)) {
            playerTiesCtr++;
            return "Tie! Both played " + playerMove + "!";
        }

        // winning logic
        if ((playerMove.equals("Rock") && cpuMove.equals("Scissors"))) {
            playerWinCtr++;
            return "Player wins! Rock breaks Scissors!";
        }
        else if (playerMove.equals("Paper") && cpuMove.equals("Rock")) {
            playerWinCtr++;
            return "Player wins! Paper covers Rock!";
        }
        else if (playerMove.equals("Scissors") && cpuMove.equals("Paper")) {
            playerWinCtr++;
            return "Player wins! Scissors cuts Paper!";
        }
        else if (cpuMove.equals("Paper") && playerMove.equals("Rock")) {
            cpuWinCtr++;
            return "CPU wins! Paper covers Rock!";
        }
        else if (cpuMove.equals("Scissors") && playerMove.equals("Paper")) {
            cpuWinCtr++;
            return "CPU wins! Scissors cuts Paper!";
        }
        else if (cpuMove.equals("Rock") && playerMove.equals("Scissors")) {
            cpuWinCtr++;
            return "CPU wins! Rock breaks Scissors!";
        }
        return "";
    }

    /**
     * updates the counts of the player's move
     * @param move player's move
     */
    private void updateCounts(String move) {
        if (move.equals("Rock")) {
            rockCtr++;
        }
        else if (move.equals("Paper")) {
            paperCtr++;
        }
        else if (move.equals("Scissors")) {
            scissorsCtr++;
        }
    }


    public class LeastUsed implements Strategy {

        /**
         * makes the method getMove specifically for the LeastUsed strategy
         * @param playerMove player's move
         * @return the cpu's move based on the LeastUsed strategy
         */
        @Override
        public String getMove(String playerMove) {
            // rock is tied for least-used or is actually least
            if (rockCtr <= paperCtr && rockCtr <= scissorsCtr) {
                // computer plays paper to win against rock
                return "Paper";
            }

            // paper is tied for least-used or is actually least
            else if (paperCtr <= rockCtr && paperCtr <= scissorsCtr) {
                // computer plays scissors to win against paper
                return "Scissors";
            }

            // scissors must be least-used because rock and paper aren't least-used
            else {
                // computer plays rock to win against scissors
                return "Rock";
            }
        }
    }

    public class MostUsed implements Strategy {
        /**
         * makes the method getMove specifically for the MostUsed strategy
         * @param playerMove player's move
         * @return the cpu's move based on the MostUsed strategy
         */
        @Override
        public String getMove(String playerMove) {
            // rock is tied for most-used or is actually most
            if (rockCtr >= paperCtr && rockCtr >= scissorsCtr) {
                // computer plays paper to win against rock
                return "Paper";
            }

            // paper is tied for most-used or is actually most
            else if (paperCtr >= rockCtr && paperCtr >= scissorsCtr) {
                // computer plays scissors to win against paper
                return "Scissors";
            }

            // scissors must be most-used because rock and paper aren't most-used
            else {
                // computer plays rock to win against scissors
                return "Rock";
            }
        }
    }

    public class LastUsed implements Strategy {
        /**
         * makes the method getMove specifically for the LastUsed strategy
         * @param playerMove player's move
         * @return the cpu's move based on the LastUsed strategy
         */
        @Override
        public String getMove(String playerMove) {
            // use the symbol that the player used on the last round
            return lastPlayerMove;
        }
    }
}