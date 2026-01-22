public class breakKeyword{
    public static void main(String arg[]){
        for(int i=0; i<=10; i++){
            if(i == 7){
                break;
            }
            System.out.print(i+ " ");
        }
        System.out.println("I am out of the loop");
    }
}