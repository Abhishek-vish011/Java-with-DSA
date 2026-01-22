public class Inheritance {
    public static void main(String arg[]){
        fish shark = new fish();
        shark.eats();
    }
}
// Base / parents
class Animals   {
     String color;

     void eats(){
        System.out.println("Eats");
     }

     void breathe(){
        System.out.println("Breathe");
     }
}

// Drive / subClass
class fish extends Animals{
    int fins;
    void swim(){
        System.out.println("Swimming");
    }
}
