class Student{
    int id;
    String name;
    Student(){   // Default Constructor
        System.out.println("Welcome to Student");
    }
    Student(int id,String name){  // Parametrized Constructor
        this.id=id;
        this.name=name;
    }
    public void display(){
        System.out.println("Student id= "+id+" Student name = "+name);
    }
    Student(Student s){  // Copy Constructor
        id=s.id;
        name=s.name;
        System.out.println("After copy= "+id+" "+name);
    }
}
public class constructor {
     public static void main(String[] args) {
        new Student();
        Student s=new Student(1,"tiwari");
        s.display();
        Student s1=new Student(s);
    }
    
}
