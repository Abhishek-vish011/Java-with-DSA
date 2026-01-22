import java.util.*;
public class Shortestpath{
    public static float displacement(String direction){
        int x = 0 , y = 0;
         for(int i=0;i<direction.length();i++){
            char dir = direction.charAt(i);
            // South
            if(dir == 'S'){
                y--;
            }else if(dir == 'N'){
                y++;
            }else if(dir == 'W'){
                x--;
            }else{
                x++;
            }
         }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        String direction = sc.next();
        System.out.println(displacement(direction));
    }
}