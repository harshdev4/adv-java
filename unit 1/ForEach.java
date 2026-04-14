import java.util.*;
public class ForEach {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(1);
        l.add(12);
        l.add(13);
        l.add(14);
        l.add(15);
        l.forEach(i->{if(i%2==0)
            System.out.println(i);
    }); //using lambda expression
        l.forEach(System.out::println);  //using method references
        List<String> ls=new ArrayList<>();
        ls.add("tiwari");
        ls.add("Harsh");
        ls.add("Hemank");
        ls.add("Devansh");
        ls.add("Ayush");
        ls.forEach(i->System.out.println(i+"! "));
        ls.forEach(i->System.out.println(i.toUpperCase()));
        ls.forEach(i->System.out.println("Hello "+i));
        ls.forEach(i->{if(i.charAt(0)=='A')
            System.out.println(i);
        });
        ls.forEach(i->{if(i.length()>5)
            System.out.println(i);
        });
    }
    
}
