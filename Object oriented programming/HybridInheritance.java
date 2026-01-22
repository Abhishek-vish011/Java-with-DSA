public class HybridInheritance {
        public static void main(String arg[]){
            shark shark1 = new shark();
            shark1.swim();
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

    class shark extends fish{
        void genes(){
            System.out.println("Inherited by fish");
        }
    }

