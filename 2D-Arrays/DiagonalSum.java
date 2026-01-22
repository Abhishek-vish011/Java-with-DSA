import java.util.*;
public class DiagonalSum{
    public static void diagonalSum(int matrix[][]){
        int pd = 0;
        int sd = 0;
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(i==j){
        //            pd+=matrix[i][j];
        //         }
        //         if(i+j == matrix.length-1){
        //             sd+=matrix[i][j];
        //         }
        //     }
        // }
        //     System.out.println(pd+ " " + sd);
        for(int i=0;i<matrix.length;i++){
            // pd
            pd+=matrix[i][i];
            // sd
            if(i != matrix.length-1-i){
            sd+=matrix[i][matrix.length-1-i];
            }
        }
        System.out.println(pd+ " " + sd);
    }
     public static void main(String arg[]){
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}};
            diagonalSum(matrix);
    }
}