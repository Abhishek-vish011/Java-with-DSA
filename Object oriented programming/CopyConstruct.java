public class CopyConstruct{
    public static void main(String args[]){
            Student s1 = new Student();
            s1.name = "abhishek";
            s1.roll = 345;
            s1.password = "cdsvd";
            s1.mark[0] = 100;
            s1.mark[1] = 40;
            s1.mark[2] = 30;


            Student s2 = new Student(s1);
            s2.password = "xrd";
            s1.mark[2] = 100;
            for(int i=0;i<3;i++){
                System.out.println(s2.mark[i]+" ");
            }

    }
}

class Student{
    String name;
    int roll;
    String password;
    int mark[];
    
    //Shallow Copy constructor
    // Student(Student s1){
    //     mark = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.mark = s1.mark;
    // }

    // DeepCopy Constructor
    Student(Student s1){
        mark = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0;i<mark.length;i++){
            this.mark[i] = s1.mark[i];
        }
    }
    Student(){
         mark = new int[3];
         System.out.println("Constructor is called...");
    }
    Student(String name){
         mark = new int[3];
        this.name = name; 
    }
    Student(int roll){
         mark = new int[3];
        this.roll = roll;
    }
}