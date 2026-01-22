public class Constructor{
    public static void main(String args[]){
        // Construction OverLoading.
            Student s1 = new Student();
            Student s2 = new Student("Abhishek");
            Student s3 = new Student(59);
            System.out.println(s1+ " "+s2.name+" "+s3.roll);
    }
}

class Student{
    String name;
    int roll;
    
    Student(){
         System.out.println("Constructor is called...");
    }
    Student(String name){
        this.name = name; 
    }
    Student(int roll){
        this.roll = roll;
    }
}