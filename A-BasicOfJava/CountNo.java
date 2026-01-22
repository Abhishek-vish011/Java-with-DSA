public class CountNo{
    public static void main(String[] args){
        int nums = 7470379;
        int count = 0;
        while(nums>0){
            count++;
            nums=nums/10;
        }
        System.out.println(count);
    }
    
}
