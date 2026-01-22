import java.util.*;
public class matrixTranspose{
    public static void transpose(int matrix[][]){
        int transMt[][] = new int[3][2];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
              transMt[j][i] = matrix[i][j];
            }
        }
        for(int i=0;i<transMt.length;i++){
            for(int j=0;j<transMt[0].length;j++){
               System.out.print(transMt[i][j]);
            }
            System.out.println();
        }
    }
    public static void main(String arg[]){
        int matrix[][] = {{1, 2, 3},
                        {4, 5, 6}};
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
              System.out.print(matrix[i][j]);
            }
            System.out.println(); 
        }               
        transpose(matrix);
    }
}