package greedy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

//https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/description/

public class MinArrowShots {

    public static void main(String[] args) {

        int[][] points = new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}};

    }

    public int findMinArrowShots(int[][] points) {

         Arrays.sort(points, Comparator.comparingInt(o -> o[1]));
         int arrowCount = 1;
         int prevEnd = points[0][1];

         for(int i=0 ; i < points.length ; i++) {
             System.out.println(points[i][0]+" "+points[i][1]);

            if(points[i][0] > prevEnd) {
                arrowCount++;
                prevEnd = points[i][1];
            }
         }

        return arrowCount;
    }
}
