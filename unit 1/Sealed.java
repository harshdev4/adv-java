//Sealed Class = A sealed class is a class that restricts which other classes can extend it.
/*Rules

Sealed class must use sealed keyword.

Must define permits clause (if subclasses are not in same file).

Subclasses must be:

final → cannot be extended

sealed → can restrict further

non-sealed → open for extension */
sealed abstract class Humans permits Harsh,Hemank,Devansh{
    abstract public void printName();
}
non-sealed class Harsh extends Humans{
    public void printName(){
        System.out.println("HI! I am Harsh");
    }
}
sealed class Hemank extends Humans permits tiwari{
        public void printName(){
        System.out.println("HI! I am Hemank");
    }
}
final class Devansh extends Humans{
    public void printName(){
        System.out.println("HI! I am Devansh");
    }
}
final class tiwari extends Hemank{
    public void printName(){
        System.out.println("HI! I am tiwari");
    }
}
public class Sealed{
    public static void main(String[] args){
        Humans h1=new Harsh();
        Humans h2=new Hemank();
        Humans h3=new Devansh();
        Humans h4=new tiwari();
        
        h1.printName();
        h2.printName();
        h3.printName();
        h4.printName();
    }
}