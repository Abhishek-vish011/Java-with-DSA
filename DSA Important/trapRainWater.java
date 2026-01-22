import java.util.*;
public class trapRainWater{
    public static int trappedRainWater(int height[]){
        int n = height.length;
        //  Calculate left max boundary - array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1;i<n;i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        //  Calculate right max boundary - array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }
         int trappedWater = 0;
        // loop
        for(int i=0; i<n; i++){

        // waterLevel = min(leftmax bound, rightmax bound)
          int waterLevel = Math.min(leftMax[i], rightMax[i]);

        // trapped water = waterLevel - height[i]
          trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }

    public static int optimizeCode(int arr[]){
        int low = 1;
        int high = arr.length-2;
        int Lmax  = arr[0];
        int Rmax = arr[arr.length-1];
        int ans = 0;

        while (low<=high) {
            Lmax = Math.max(Lmax, arr[low]);
            Rmax  = Math.max(Rmax, arr[high]);
            if(Lmax < Rmax){
               ans+= Lmax - arr[low];
               low++;
            }else{
                ans+= Rmax - arr[high];
                high--;
            }
        }
        return ans;
    }
    public static void main(String arg[]){
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println(trappedRainWater(height));
        System.out.println(optimizeCode(height));
    }
}