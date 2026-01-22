public class MultiLevelInheritance {
        public static void main(String arg[]){
            Dog dobby = new Dog();
            dobby.eats();
            dobby.legs = 5;
            System.out.println(dobby.legs);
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
    
    class Mammal extends Animals{
          int legs;
    }
    // Drive / subClass
    class Dog extends Mammal{
        String breed;
    }
    
