interface calculator{
    int calculate(int x,int y);
}
public class Calculator1 {
    public static void main(String[] args) {
       calculator add=(a,b)->a+b;
       calculator sub=(a,b)->a-b;
       calculator multi=(a,b)->a*b;
       calculator divide=(a,b)->a/b;
       System.out.println(add.calculate(10,20));
       System.out.println(sub.calculate(20,10));
       System.out.println(multi.calculate(10,20));
       System.out.println(divide.calculate(20,10));
    }
    
}
