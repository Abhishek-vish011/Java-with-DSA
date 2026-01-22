public class Abstraction {
    public static void main(String[] args) {
       Mustag myHorse = new Mustag();
       myHorse.eats();
    }
}

abstract class  Animals {
    Animals(){
        System.out.println("Animal constructor called");
    }
 void eats(){
    System.out.println("Animals eats");
 }

 abstract void walk();
    
}

class Horse extends Animals{
    Horse(){
        System.out.println("Horse constructor called");
    }
    void walk(){
        System.out.println("Walk on 4 legs");
    }
}

class Mustag extends Horse{
    Mustag(){
        System.out.println("Mustag constructor called");
    }
}

class Chicken extends Animals{
    void walk(){
        System.out.println("Walk on 2 legs");
    }
}