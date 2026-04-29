package com.ar.IterativeStatements;

import java.util.Arrays;

public class AddArrayExample {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2, 1},
                {9, 7, 2},
                {7, 6, 4}
        };

        int[][] b = {
                {2, 6, 8},
                {0, 1, 3},
                {1, 2, 4}
        };

        int[][] result = new int[a.length][a[0].length];
        //This line creates a new 2D array (matrix) named result with the same size as array a:
        // a.length gives the number of rows, and a[0].length gives the number of columns in each row,
        // so new int[a.length][a[0].length] means “create a matrix with the same rows and columns as a,”
        // and all elements are initialized to 0 by default.

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
                /*This code creates a new 2D array called result with the same size as array a,
                then uses two nested loops to go through each row (i) and each column (j),
                and at every position it adds the corresponding elements from arrays
                a and b (i.e., a[i][j] + b[i][j]) and stores that sum into result[i][j],
                 effectively performing element-wise addition of two matrices*/
            }
        }

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}
