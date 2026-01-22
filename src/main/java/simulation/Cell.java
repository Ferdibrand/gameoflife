package simulation;

import java.util.ArrayList;

public class Cell {
    private final Grid grid;
    private final int gridX;
    private final int gridY;
    private boolean living;

    public Cell(Grid grid, int gridX, int gridY) {
        this.grid = grid;
        this.gridX = gridX;
        this.gridY = gridY;

        grid.setCell(this, gridX, gridY);
    }

    public boolean isLiving() {
        return living;
    }

    public void setLiving(boolean living) {
        this.living = living;
    }

    public ArrayList<Cell> getNeighbours() {
        int maxX = grid.getWidth() - 1;
        int maxY = grid.getHeight() - 1;

        ArrayList<Cell> neighbours = new ArrayList<>();

        //To avoid checking cells off the edge of the grid.
        int leftCheck = Math.max(0, gridX - 1);
        int rightCheck = Math.min(maxX, gridX + 1);
        int topCheck = Math.max(0, gridY - 1);
        int bottomCheck = Math.min(maxY, gridY + 1);

        for (int y = topCheck; y <= bottomCheck; y++) {
            for (int x = leftCheck; x <= rightCheck; x++) {
                Cell targetCell = grid.getCell(x, y);
                if (targetCell != this) {
                    neighbours.add(targetCell);
                }
            }
        }

        return neighbours;
    }

    public int getNumLivingNeighbours() {
        int numLiving = 0;
        for (Cell cell : getNeighbours()) {
            if (cell.living) {
                numLiving++;
            }
        }
        return numLiving;
    }
}
