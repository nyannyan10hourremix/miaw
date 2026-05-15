package org.example.arrays;

import java.util.Arrays;

public class Array2d {
    static void main() {
        int[][] house = new int[2][5];
        house[0][0]=33;
        house[0][1]=46;
        house[0][2]=2;
        house[0][3]=13;
        house[0][4]=563;
        house[1][0]=1;
        house[1][1]=4;
        house[1][2]=434;
        house[1][3]=12;
        house[1][4]=421;
        //System.out.println(Arrays.deepToString(house));
        for(int i = 0; i<house.length; i++){
            for(int j =0; j<house[i].length;i++){
                System.out.print(house[i][j]+" ");
            }
        }
    } 
}
