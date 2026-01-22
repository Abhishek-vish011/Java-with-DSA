import java.util.*;
public class rotationArray{
    // public static int afterRotation(int nums[], int target){
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]==target){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
    // public static int search(int nums[], int target){
    //     int min = minSearch(nums);
    //     if(nums(min) <= target && target <= nums(nums.length-1)){
    //         return search(nums,min,nums.length-1,target);
    //     }else{
    //         return search(nums,0,min,target);
    //     }
    // }
    // public static int minSearch(int nums[]){
    //     int left = 0;
    //     int right = nums.length-1;
    //     while(left<right){
    //         int mid = left + (right - left)/2;
    //         if(mid > 0 && nums[mid-1] > nums[mid]){
    //             return mid;
    //         }else if(nums[left] <= nums[mid] && nums[mid] > nums[right]){
    //             left = mid-1;
    //         }else{
    //             right = mid+1;
    //         }
    //     }
    //     return left;
    // }
    public static int search(int nums[], int left, int right,int target){
        int l = left;
        int r = right;
        while(l<=r){
            int mid = l + (r-l)/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[mid]>target){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }
        return -1;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int nums[] = new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i] = sc.nextInt();
        }
        int target = 3;
        int left = 0;
        int right = nums.length-1;
        System.out.println(search(nums, left, right, target));
    }
}