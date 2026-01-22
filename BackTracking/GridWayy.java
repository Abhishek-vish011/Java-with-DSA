import java.util.Scanner;

public class GridWayy {

    public static int gridWay(int i, int j, int n, int m){
        if(i == n-1 && j == m-1){
            return 1;
        }else if(i == n || j ==n){
            return 0;
        }

        int way1 = gridWay(i+1, j, n, m);
        int way2 = gridWay(i, j+1, n, m);

        return way1 + way2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.close();
       System.out.println( gridWay(0, 0, n, m));
    }
    
}
