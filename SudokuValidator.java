import java.util.*; 
 
public class SudokuValidator { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] grid = new int[9][9]; 
 
        System.out.println("Enter 9x9 Sudoku puzzle (row by row):"); 
        for (int i = 0; i < 9; i++) { 
            String[] nums = sc.nextLine().split(" "); 
            for (int j = 0; j < 9; j++) { 
                grid[i][j] = Integer.parseInt(nums[j]); 
            } 
        } 
 
        if (isValidSudoku(grid)) { 
            System.out.println("Sudoku solution is valid."); 
        } else { 
            System.out.println("Sudoku solution is invalid."); 
        } 
    } 
 
    private static boolean isValidSudoku(int[][] grid) { 
        for (int i = 0; i < 9; i++) { 
            if (!isValidRow(grid, i) || !isValidColumn(grid, i)) return false; 
        } 
 
        for (int row = 0; row < 9; row += 3) { 
            for (int col = 0; col < 9; col += 3) { 
                if (!isValidBox(grid, row, col)) return false; 
            } 
        } 
 
        return true; 
    } 
 
    private static boolean isValidRow(int[][] grid, int row) { 
        boolean[] seen = new boolean[10]; 
        for (int num : grid[row]) { 
            if (num < 1 || num > 9 || seen[num]) return false; 
            seen[num] = true; 
        } 
        return true; 
    } 
 
    private static boolean isValidColumn(int[][] grid, int col) { 
        boolean[] seen = new boolean[10]; 
        for (int i = 0; i < 9; i++) { 
            int num = grid[i][col]; 
            if (num < 1 || num > 9 || seen[num]) return false; 
            seen[num] = true; 
        } 
        return true; 
    } 
 
    private static boolean isValidBox(int[][] grid, int startRow, int startCol) { 
        boolean[] seen = new boolean[10]; 
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 3; j++) { 
                int num = grid[startRow + i][startCol + j]; 
                if (num < 1 || num > 9 || seen[num]) return false; 
                seen[num] = true; 
            } 
        } 
        return true; 

        
    } 
        
} 