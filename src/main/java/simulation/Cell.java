package simulation;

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

    public Grid getGrid() {
        return grid;
    }

    public int getGridX() {
        return gridX;
    }

    public int getGridY() {
        return gridY;
    }

    public boolean isLiving() {
        return living;
    }

    public void setLiving(boolean living) {
        this.living = living;
    }

    public int getNumLivingNeighbours() {
        maxX = grid.getMaxX();
        maxY = grid.getMaxY();

        int numLivingNeighbours = 0;

        //To avoid checking cells off the edge of the grid.
        int leftCheck = Math.max(0, gridX - 1);
        int rightCheck = Math.min(maxX, gridX + 1);
        int topCheck = Math.max(0, gridY - 1);
        int bottomCheck = Math.min(maxY, gridX + 1);

        for (int r = topCheck; r <= bottomCheck; r++) {
            for (int c = leftCheck; c <= rightCheck; c++) {

            }
        }
    }
}
