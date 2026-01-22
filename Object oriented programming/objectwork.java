 class Employee {
      String name;
      int salary;

      Employee(String name, int salary){
          this.name = name;
          this.salary = salary;
     }
     public  void display(){
         System.out.println("Name: "+ name);
         System.out.println("Salary: "+ salary);
     }
}



public class objectwork {
    public static void main(String args[]){
       Employee em = new Employee("abhishek", 1200);
       em.display();
    }
}
