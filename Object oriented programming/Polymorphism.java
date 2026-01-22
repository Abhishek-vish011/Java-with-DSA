public class Polymorphism {
    public static void main(String args[]){
        Deer d = new Deer();
        d.eats();
       Calculator operation = new Calculator();
       System.out.println(operation.sum(1, 5));
       System.out.println(operation.sum((float)1.6, (float)5.2));
       System.out.println(operation.sum(1, 5, 8));
    }
}

class Animals{
    void eats(){
        System.out.println("eat anything");
    }
}

class Deer extends Animals{
    void eats(){
        System.out.println("Eat grasses");
    }
}

class Calculator{
    int sum(int a, int b){
       return a+b;
    }
    
    float sum(float a, float b){
        return a+b;
    }

    int sum(int a, int b, int c){
        return a+b+c;
    }
}
