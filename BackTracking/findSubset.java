public class findSubset {
    public static void findsubsets(String sets, String ans, int i){
        if(i == sets.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return;
        }

        // yes choice
        findsubsets(sets, ans+sets.charAt(i), i+1);
        // no choice
        findsubsets(sets, ans, i+1);
    }
    public static void main(String args[]){
        String sets = "abc";
        findsubsets(sets, "", 0);
    }
    
}
