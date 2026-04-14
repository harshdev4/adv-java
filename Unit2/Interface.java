interface Shape{
    public void calculate(int x);
}
class Square implements Shape{
    public void calculate(int x){
        System.out.println(x*x);
    }
}
public class Interface {
    public static void main(String[] args) {
        Shape s=new Square();
        s.calculate(5);
    }
    
}
