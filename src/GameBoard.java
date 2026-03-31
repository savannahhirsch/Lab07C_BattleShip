import javax.swing.*;
import java.awt.*;

public class GameBoard extends JPanel {
    private CellButton[][] grid = new CellButton[10][10];
    private GameState state;

    public GameBoard(GameState state) {
        this.state = state;
        setLayout(new GridLayout(10, 10));
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                grid[r][c] = new CellButton(r, c, this);
                add(grid[r][c]);
            }
        }
    }

    public CellButton getCell(int r, int c) {
        return grid[r][c];
    }

    public GameState getState() {
        return state;
    }

    public CellButton[][] getGrid() {
        return grid;
    }
}