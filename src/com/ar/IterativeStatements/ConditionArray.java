package com.ar.IterativeStatements;

import java.util.Arrays;

public class ConditionArray {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2, 1},
                {9, 7, 2},
                {7, 6, 4}
        };

        int[][] b = {
                {1, 6, 1},
                {0, 7, 3},
                {1, 6, 4}
        };

        int[][] result = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] == b[i][j]) {
                    result[i][j] = 1;
                } else {
                    result[i][j] = 0;
                }
            }
        }

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}
