public class P6_Two_Dimensional_Grid_Outer_Border {
    static void main() {
        int[][] grid = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int outerSum = 0;
        int innerSum = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(i == 1 && j != 0 && j != 3) {
                    innerSum += grid[i][j];
                    continue;
                }
                outerSum += grid[i][j];
            }
        }

        System.out.println("Outer Border Sum: " + outerSum);
        System.out.println("Interior Sum: " + innerSum);
    }
}
