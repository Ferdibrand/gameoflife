package simulation;

public class Grid {
    private final Cell[][] matrix;
    private final int height;
    private final int width;

    public Grid(int width, int height) {
        this.height = height;
        this.width = width;
        matrix = new Cell[height][width];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                new Cell(this, x, y);
            }
        }
    }

    public Grid(Cell[][] matrix) {
        this.matrix = matrix;
        this.height = matrix.length;
        this.width = matrix[0].length;
    }

    public void setCell(Cell cell, int x, int y) {
        matrix[y][x] = cell;
    }

    public Cell getCell(int x, int y) {
        return matrix[y][x];
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}
