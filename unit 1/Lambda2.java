import java.util.*;
@FunctionalInterface
interface Add{
    int addition(int a,int b);
}
/*  Lambda with Zero Parameters 
    Syntax: () -> System.out.println("Zero parameter lambda");*/
interface ZeroParameter{
    void display();
}
public class Lambda2 {
    public static void main(String[] args) {
        ArrayList <Integer> num=new ArrayList<>();
        num.add(45);
        num.add(55);
        num.add(44);
        num.add(50);
        ZeroParameter zp=()->{
            System.out.println("Zero Parameter Lambda Expression");
            System.out.println("tiwari Srivastava");
        };
        zp.display();
        System.out.println("All elements");
        /* Lambda with a Single Parameter
           Syntax: ((p) -> System.out.println("One parameter: " + p););
           It is not mandatory to use small brackats for single parameter */
        num.forEach(n->System.out.println(n));
        System.out.println("Print Even Number");
        num.forEach(n->{
            if(n%2==0)
                System.out.println(n);
        });
        /*Lambda Expression with Multiple Parameters
Syntax: (p1, p2) -> System.out.println("Multiple parameters: " + p1 + ", " + p2); */
        Add add=(a,b)->a+b;
        int result=add.addition(10, 25);
        System.out.println("Sum: "+result);
    }   
}
