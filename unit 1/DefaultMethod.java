/*Default Metho of Interface
Interfaces can now have both abstract and default methods.
Default methods provide backward compatibility without breaking existing code.
They allow API evolution and support new features like Streams and Lambdas. */
interface Example1{
    public void square(int a);
    default void display(){
        System.out.println("Default method is executed of Example 1");
    }
}
interface Example2{
    default void display(){
        System.out.println("Default method is executed of Example 2");
    }
}

public class DefaultMethod implements Example1,Example2{
    public void square(int a)
    {
        System.out.println(a*a);
    }
    public void display(){
            Example1.super.display();
            Example2.super.display();
        }
    public static void main(String[] args) {
        DefaultMethod d=new DefaultMethod();
        d.square(5);
        d.display();
        
    }
    
}
