import java.util.List;

public class Ship {
    private List<CellButton> cells;

    public Ship(List<CellButton> cells) {
        this.cells = cells;
        for (CellButton c : cells) c.setShip();
    }

    public boolean isSunk() {
        return cells.stream().allMatch(CellButton::isClicked);
    }

    public boolean containsCell(CellButton cell) {
        return cells.contains(cell);
    }
}