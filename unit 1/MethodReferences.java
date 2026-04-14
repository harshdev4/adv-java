import java.util.*;

@FunctionalInterface
interface message{
    void show();
}
@FunctionalInterface
interface Name{
    Demo show();
}
class Demo{
    //Non static method references  Syntax : ClassName::staticMethodName
    void print(){
        System.out.println("tiwari Srivastava");
    }
}
 public class MethodReferences {
    static void display(){
        System.out.println("Hello,Java");
    }
    // Reference to an Instance Method of a Particular Object Syntax : objectReference::instanceMethod
    static void square(int x){
        System.out.println(x*x);
    }
    public static void main(String[] args) {
        message m=MethodReferences::display;   //ClassName::staticMethodName
        m.show();  
        List<Integer> num=Arrays.asList(2,3,4);
        num.forEach(MethodReferences::square);
        Demo d=new Demo();
       message name=d::print;  //objectReference::instanceMethod
       name.show(); 
       //  Reference to an Instance Method of an Arbitrary Object Synatax: ClassName::instanceMethod  
       List<String> nam=Arrays.asList("tiwari","Harsh","Hemank","Devansh");
       nam.stream().map(String::toUpperCase).forEach(System.out::println); //ClassName::instanceMethod
       nam.stream().map(String::length).forEach(System.out::println);
       // Reference to a Constructor Syntax : ClassName::new
       Name m1=Demo::new; //ClassName::new
       Demo obj=m1.show();
       obj.print();

    }    
}
