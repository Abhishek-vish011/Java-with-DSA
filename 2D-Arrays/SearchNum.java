import java.util.*;
public class SearchNum{
    public static int smallerLarger(int matrix[][]){
        int small = Integer.MAX_VALUE;
        int large = Integer.MIN_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(small>matrix[i][j]){
                   small = matrix[i][j];
                }
                if(large<matrix[i][j]){
                    large = matrix[i][j];
                }
            }
        }
        System.out.print(small+ " " + large);
        return 0;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Row number: ");
        int n = sc.nextInt();
        System.out.print("Enter a Column number: ");
        int m = sc.nextInt();
        int matrix[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    smallerLarger(matrix);
    }
}