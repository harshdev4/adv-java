@FunctionalInterface
interface Add{
    int addition(int a,int b);
}
public class Lambda1{
    public static void main(String[] args) {
        //Lambda Expression
        Add add=(a,b)->a+b;
        int result=add.addition(10, 25);
        System.out.println("Sum: "+result);
    }
}