class Student{
    int id;
    String name;
    static String college="KIET";  // static variable
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
    public  void display(){
        System.out.println(id+" "+name+" "+college);
    }
    public static void greeting(){  //static method
        System.out.println("Good Morning");
    }
    static{   //static block
        System.out.println("Kitna padhega ");
    }
}
public class Static {
    public static void main(String[] args) {
        Student s1=new Student(1,"tiwari" );
        Student s2=new Student(2, "Harsh");
        s1.display();
        s2.display();
        s1.college="tiwari Srivastava";
        s2.display();
        Student.greeting(); 
        System.out.println(Student.college); 

    }
    
}
