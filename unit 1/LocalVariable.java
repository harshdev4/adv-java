/*Local Variable Type Inference
In Java, type inference refers to the automatic detection of the datatype of a variable, done generally at compiler time */
import java.util.*;
public class LocalVariable {
    static int sum(){
        var a=5;       // In a Static/Instance Initialization Block
        var b=10;
        return a+b;
    }
    LocalVariable(){
        var z=10;    // constructer
        System.out.println(" Hi ! Bro "+z);
    }
    public static void main(String[] args) {
        System.out.println(LocalVariable.sum());
        var x=5;         //As a Local Variable
        var y=10;
        System.out.println(x*y);
        var ans=Arrays.asList(1,2,3);
        for(var num:ans){         //As an Iteration Variable in an Enhanced For-loop
            System.out.println(num);
        }
        new LocalVariable();  
        // text block 
        /* Syntax :    str = """
                           statements
                              """;
         */
        String str="""
                tiwari (Prayagraj)
                Harsh  (Etawah)
                Hemank  (Agra)
                Devansh  (Muradabad)
                """;
        System.out.println(str);      
    }
}
