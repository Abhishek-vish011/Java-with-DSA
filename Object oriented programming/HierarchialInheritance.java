public class HierarchialInheritance {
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
       void swim(){
        System.out.println("Fish swimming in ocean");
       }
    }
    class bird extends Animals{
       void fly(){
        System.out.println("Bird flies in the sky");
       }
    }
    class Mammal extends Animals{
       void walk(){
        System.out.println("Human walk together");
       }
    }

