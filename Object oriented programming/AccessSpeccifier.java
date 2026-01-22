public class AccessSpeccifier{
     public static void main(String args[]){
        BankAccount myAcc = new BankAccount();
        myAcc.username = "AtulAyush";
      //  myAcc.password = "sadsadg"; //Can't be accessible
         myAcc.setPassword("ksirhfl");
        System.out.println(myAcc.username);
     }
}

class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    System.out.println(password);
    }
}