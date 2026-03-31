import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainFrame extends JFrame {
    private GameBoard board;
    private GameState state;
    private List<Ship> ships;
    private JLabel missLabel, strikeLabel, totalMissLabel, totalHitLabel;

    public MainFrame() {
        setTitle("Battleship");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        state = new GameState();
        board = new GameBoard(state);
        ships = new ShipPlacer(board).placeShips();

        JPanel statusPanel = new JPanel(new GridLayout(1, 4));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Game Status"));
        missLabel = new JLabel("Miss: 0");
        strikeLabel = new JLabel("Strike: 0");
        totalMissLabel = new JLabel("Total Miss: 0");
        totalHitLabel = new JLabel("Total Hit: 0");
        statusPanel.add(missLabel);
        statusPanel.add(strikeLabel);
        statusPanel.add(totalMissLabel);
        statusPanel.add(totalHitLabel);

        JPanel controlPanel = new JPanel();
        JButton replayBtn = new JButton("Play Again");
        JButton quitBtn = new JButton("Quit");
        controlPanel.add(replayBtn);
        controlPanel.add(quitBtn);

        replayBtn.addActionListener(this::handleReplay);
        quitBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to play again?",
                    "Quit",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new MainFrame();
            } else if (choice == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        });
        add(statusPanel, BorderLayout.NORTH);
        add(board, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void updateLabels() {
        missLabel.setText("Miss: " + state.missCount);
        strikeLabel.setText("Strike: " + state.strikeCount);
        totalMissLabel.setText("Total Miss: " + state.totalMiss);
        totalHitLabel.setText("Total Hit: " + state.totalHit);
    }

    private void handleReplay(ActionEvent e) {
        int choice = JOptionPane.showConfirmDialog(this, "Start a new game?", "Replay", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            new MainFrame();
        }
    }
    public void handleGameOver(boolean playerWon) {
        String msg = playerWon
                ? "You sunk all the ships! You win!\nPlay again?"
                : "You reached 3 strikes. You lose.\nPlay again?";

        int choice = JOptionPane.showConfirmDialog(
                this,
                msg,
                "Game Over",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            new MainFrame();
        } else {

            for (CellButton[] row : board.getGrid()) {
                for (CellButton cell : row) {
                    cell.setEnabled(false);
                }
            }
        }
    }

    public List<Ship> getShips() {
        return ships;
    }
}