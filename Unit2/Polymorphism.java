class Calcualtor{
    public int sum(int a,int b){
        return a+b;
    }
    public long sum(int a,long b){
        return a+b;
    }
}
class Animal{
    void sound(){
        System.out.println("Animal");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog");
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Calcualtor c=new Calcualtor();
       System.out.println( c.sum(4,5));
        System.out.println(c.sum(5,45));
        Animal a=new Dog(); //upcasting
        a.sound();   //Dynamic method dispatch
    }
    
}
