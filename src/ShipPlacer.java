import java.util.*;

public class ShipPlacer {
    private GameBoard board;
    private int[] sizes = {5, 4, 3, 3, 2};

    public ShipPlacer(GameBoard board) {
        this.board = board;
    }

    public List<Ship> placeShips() {
        List<Ship> ships = new ArrayList<>();
        Random rand = new Random();

        for (int size : sizes) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);
                List<CellButton> candidate = new ArrayList<>();

                for (int i = 0; i < size; i++) {
                    int r = row + (horizontal ? 0 : i);
                    int c = col + (horizontal ? i : 0);
                    if (r >= 10 || c >= 10 || board.getCell(r, c).hasShip()) {
                        candidate.clear();
                        break;
                    }
                    candidate.add(board.getCell(r, c));
                }

                if (candidate.size() == size) {
                    ships.add(new Ship(candidate));
                    placed = true;
                }
            }
        }

        return ships;
    }
}