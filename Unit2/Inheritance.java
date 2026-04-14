//  Inheritance  or Hybrid Inheritance
class Animal{
  final  int x=10;
    void displayAnimal(){
        System.out.println("Animal");
    }
}
class Dog extends Animal{  // Single Level
   final void displayDog(){
        this.dog("jack");
        System.out.println("Dog "+super.x);
    }
    void dog( String name){
        System.out.println(name+" the dog");
    }
}
class Bark extends Dog{  //Multi-level
    
    void displayBark(){ 
        super.displayDog();
        System.out.println("Dog barks");
    }
}
final class Cat extends Animal{
    void displayCat(){
        System.out.println("Cat"); //Hierarchical 
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Bark b=new Bark();
        Cat c=new Cat();
        b.displayAnimal();
        b.displayBark();
        c.displayCat();
    }
    
}
