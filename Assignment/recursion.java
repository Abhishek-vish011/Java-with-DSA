public class recursion {
    // public static void searchidx(int arr[], int key, int i){
    //     if(i == arr.length){
    //        return;
    //     }
    //     if(arr[i] == key){
    //        System.out.print(i+" ");
    //     }
    //     searchidx(arr, key, i+1);
    // }
    // public static void main(String[] args) {
    //     int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
    //     int key = 2;
    //     searchidx(arr, key, 0);
    //     System.out.println();
    // }

    static String digit[] = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

    public static void printnumbers(int number){
        if(number == 0){
            return;
        }

        int lastdigit = number%10;
        printnumbers(number/10);
        System.out.print(digit[lastdigit]+" ");
    }
    public static int countString(String str){
       if(str.length() == 0){
        return 0;
       }
       return countString(str.substring(1))+1;
    }
    public static void main(String[] args) {
        // int number = 2018;
        // printnumbers(number);

        String str = "Abhishek";
        System.out.println(countString(str));
    }
    
}
