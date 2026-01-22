public class TypeCasting{
    public static void main(String[] args){
        // Casting
        int p = 100;
        int fp = p + (int)18.0;
        System.out.println(fp);

        int name = (int)'A';
       System.out.println(name);
       
       char ch = 'a';
       int num1 = ch;
       System.out.println(num1);

       char num = (char)90;
       System.out.println(num);

    //  constant
    final float PI = 3.14F;
    System.out.println(PI);
    }
}