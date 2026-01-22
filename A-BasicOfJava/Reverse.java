public class Reverse{
    public static void main(String[] args){
       int nums = 235426;
       int newNum = 0;
       while(nums>0){
          int digits = nums%10;
          newNum = (newNum*10)+digits;
          nums=nums/10;
       }
       System.out.println("This Reverse No. is " +newNum);
    }
}