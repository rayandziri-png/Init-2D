// Init2D.java
// Practice program for 2D arrays (declaration, initialization, loops)

public class Init2D {
    public static void main(String[] args) {

        // 1. Declare and initialize a 2D array with an initializer list
        String[][] board = {
                { "close", "quarter" },
                { "moon", "rock" },
                { "band", "stand" },
                { "out", "shine" }
        };

        // 2. Print the object reference of each row using an enhanced for loop
        System.out.println("Row references:");
        for (String[] row : board) {
            System.out.println(row);
        }
        System.out.println();

        // 3. Print all elements in row-major order using enhanced for loops
        System.out.println("Row-major traversal (enhanced for loop):");
        for (String[] row : board) {
            for (String col : row) {
                System.out.print(col + "\t"); // format with tab
            }
            System.out.println(); // next row
        }
        System.out.println();

        // 4. Modify the first element of the array
        board[0][0] = "fourth";

        // 5. Print all elements in row-major order using indexed for loops
        System.out.println("Row-major traversal (indexed for loop):");
        for (int i = 0; i < board.length; i++) { // number of rows
            for (int j = 0; j < board[i].length; j++) { // number of columns in row i
                System.out.print(board[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();

        // 6. Print all elements in column-major order using indexed for loops
        System.out.println("Column-major traversal (indexed for loop):");
        for (int j = 0; j < board[0].length; j++) { // number of columns
            for (int i = 0; i < board.length; i++) { // number of rows
                System.out.print(board[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();

        // 7. Print total number of elements using length property
        int totalElements = board.length * board[0].length;
        System.out.println("Total elements in board: " + totalElements);
    }
}