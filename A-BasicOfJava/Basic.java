public class Basic{

    public static void main(String[] args){
        System.out.println("Hello world");
        // Primitive Data type

     byte age = 30;   // 1.byte - 1[-128 to 127]
      // 2.short - 2
     int phone = 1234567890;  // 3.int - 4
     long hone = 1234567890L; // 4.long - 8
     float pi = 3.14F;// 5.float - 4
        // 6.double - 8
     char letter = 'A'; // 7.char - 2
     boolean isAdult = true;  // 8.boolean - 1 true/fale

    //  Non-primitive type
    // 1.String
    String name = new String("Avhi");
    System.out.println(name.length()); 

    String name1 = "Abhishek";
    String name2 = "Vishwakarma";
    String name3 = name1 + " " +name2;
    System.out.println(name3);

    String boy = "Abhishek";
    System.out.println(boy.charAt(0));
    // Replace
    System.out.println(boy.replace('A','b'));

    // SubString
    String stud = "AbhishekVishwakarma";
    System.out.println(stud.substring(0, 8));
        
    }
}