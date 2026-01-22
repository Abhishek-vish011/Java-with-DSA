public class insideSpacePyramid {
    public static void main(String args[]){
        int n = 8;
        int val = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("\t");
            }
            for(int j=1;j<=i;j++){
                System.out.print(val+"\t\t");
                val++;
            }
            System.out.println();
        }
    }
}
