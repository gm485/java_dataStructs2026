package project_testing;

import javax.swing.*;
import javax.swing.SwingUtilities;
import java.awt.*;

public class MazeViewer {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int defaultRows = 10;
            int defaultCols = 10;
            int[] size = promptForGridSize(defaultRows, defaultCols);
            int rows = size[0];
            int cols = size[1];

            int cellSize = Math.max(12, Math.min(28, 750 / Math.max(rows, cols)));
            Grid grid = new Grid(40,40);
            MazePanel panel = new MazePanel(grid, 28);

            JButton solveButton = new JButton("Solve");
            solveButton.addActionListener(e -> {
                Cell start = grid.getCell(0, 0);
                Cell end = grid.getCell(grid.getRows() -1, grid.getCols() -1);
                Cell[] path = grid.solveBFS(start, end);
                panel.setPath(path);
            });

            JFrame frame = new JFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.add(panel, BorderLayout.CENTER);
            frame.add(solveButton, BorderLayout.SOUTH);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            System.out.println("All cells visited " + grid.isAllVisited());
            //get random cell and show neighbours

        });
    }

    private static int[] promptForGridSize(int defaultRows, int defaultCols) {
        while ( true ) {
            String input = JOptionPane.showInputDialog(null, "Please enter the size of the grid",
                    JOptionPane.QUESTION_MESSAGE);

            if (input == null){
                return new int[]{defaultRows, defaultCols};
            }

            String trimmed = input.trim();
            if (trimmed.isEmpty()){
                return new int[]{defaultRows, defaultCols};
            }

            String[] parts = trimmed.split("[,xX\\s]+");
            if (parts.length == 2){
                try{
                    int rows = Integer.parseInt(parts[0]);
                    int cols = Integer.parseInt(parts[1]);
                    if (rows >= 2 && cols >= 2){
                        return new int[] {rows, cols};
                    }
                }catch (NumberFormatException e) {

                }
            }
            JOptionPane.showMessageDialog(null,
                    "please enter two whole greater than 2",
                    "invalid grid size",
                    JOptionPane.WARNING_MESSAGE);
        }

    }
}
