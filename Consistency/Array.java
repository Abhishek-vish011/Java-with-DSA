public class Array{
    public static void main(String args[]){
        int arr[][] = {{1, 3, 7}, {2, 4, 8}, {3, 5, 9}};
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                  System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(i==j){
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(i+j == arr.length-1){
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }
    }
}