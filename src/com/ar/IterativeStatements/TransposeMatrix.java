package com.ar.IterativeStatements;

import java.util.Arrays;

public class TransposeMatrix {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 8, 4},
                {9, 7, 2},
                {7, 6, 4}
        };

        int[][] transpose = new int[arr[0].length][arr.length];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                transpose[j][i] = arr[i][j];
            }
        }

        for (int[] row : transpose) {
            System.out.println(Arrays.toString(row));
        }
    }

}
