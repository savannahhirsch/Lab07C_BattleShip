import javax.swing.*;
import java.awt.*;

public class CellButton extends JButton {
    private int row, col;
    private boolean hasShip = false;
    private boolean clicked = false;
    private GameBoard board;

    public CellButton(int row, int col, GameBoard board) {
        this.row = row;
        this.col = col;
        this.board = board;
        setText("~");
        setBackground(Color.WHITE);

        setOpaque(true);
        setContentAreaFilled(true);
        setBorderPainted(true);
        setFocusPainted(false);

        addActionListener(e -> handleClick());
    }

    public void setShip() {
        hasShip = true;
    }

    public boolean hasShip() {
        return hasShip;
    }

    public boolean isClicked() {
        return clicked;
    }

    private void handleClick() {
        if (clicked) return;
        clicked = true;
        setEnabled(false);
        GameState state = board.getState();
        MainFrame frame = (MainFrame) SwingUtilities.getWindowAncestor(this);

        if (hasShip) {

            setText("X");
            setBackground(Color.RED);
            state.totalHit++;
            state.missCount = 0;


            Ship sunkShip = frame.getShips().stream()
                    .filter(ship -> ship.containsCell(this))
                    .findFirst().orElse(null);

            if (sunkShip != null && sunkShip.isSunk()) {
                boolean allSunk = frame.getShips().stream().allMatch(Ship::isSunk);
                if (allSunk) {
                    frame.updateLabels();
                    frame.handleGameOver(true);
                    return;
                } else {
                    JOptionPane.showMessageDialog(frame, "Ship Sunk!");
                }
            }
        } else {

            setText("M");
            setBackground(Color.YELLOW);
            state.missCount++;
            state.totalMiss++;

            if (state.missCount == 5) {
                state.strikeCount++;
                state.missCount = 0;
            }

            if (state.strikeCount == 3) {
                frame.updateLabels();
                frame.handleGameOver(false);
                return;
            }
        }

        frame.updateLabels();
    }
}