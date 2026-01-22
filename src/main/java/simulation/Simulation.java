package simulation;

import java.util.Scanner;

public class Simulation {
    private Grid grid;
    private int evolution;

    public Simulation(int width, int height) {
        grid = new Grid(width, height);
        evolution = 0;
    }

    public Grid getGrid() {
        return grid;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                Cell targetCell = grid.getCell(x, y);
                if (targetCell.isLiving()) {
                    builder.append("█");
                }
                else {
                    builder.append(" ");
                }
            }
            builder.append("\n");
        }

        builder.append("Evolution: " + evolution);

        return builder.toString();
    }

    public void evolve() {
        boolean[][] willSetLiving = new boolean[grid.getHeight()][grid.getWidth()];

        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {
                Cell targetCell = grid.getCell(x, y);
                int numLivingNeighbours = targetCell.getNumLivingNeighbours();
                if (targetCell.isLiving()) {
                    willSetLiving[y][x] = numLivingNeighbours >= 2 && numLivingNeighbours <= 3;
                }
                else {
                    willSetLiving[y][x] = numLivingNeighbours == 3;
                }
            }
        }

        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {
                grid.getCell(x, y).setLiving(willSetLiving[y][x]);
            }
        }

        evolution++;
    }

    public void enableCommands() {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        while (!input.equals("/quit")) {
            if (input.equals("/evolve")) {
                evolve();
                System.out.println(this);
            }
            else if (input.indexOf("/cell(") == 0) {

                // /cell(25,3,true)
                int firstCommaIndex = input.indexOf(",");
                int secondCommaIndex = input.indexOf(",", firstCommaIndex + 1);
                int x = Integer.parseInt(input.substring(6, firstCommaIndex));
                int y = Integer.parseInt(input.substring(firstCommaIndex + 1, secondCommaIndex));
                boolean living = Boolean.parseBoolean(input.substring(secondCommaIndex + 1, input.length() - 1));

                grid.getCell(x, y).setLiving(living);
                System.out.println(this);
            }
            else if (input.equals("/reset")) {
                grid = new Grid(grid.getWidth(), grid.getHeight());
            }
            input = scan.nextLine();
        }
    }

}
