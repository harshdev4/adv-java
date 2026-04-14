import java.util.*;
interface Example{
    public int greater(int a,int b);
}
interface Example2{
    public boolean lieBetween(int a,int b,int c);
}
public class Practice{
    public static void main(String[] args) {
        Example e=(a,b)->{
            if(a>b)
                return a;
            else 
                return b;
        };
        Example2 f=(a,b,c)->{
            if(c>a && c<b)
                return true;
            else 
                return false;
        };
        System.out.println(f.lieBetween(4,6,5));
        System.out.println(e.greater(5,7));
        List<String> num=Arrays.asList("harsh","tiwari","ayush");
        num.forEach((a)->System.out.println(a.toUpperCase()));
        List<Integer> n=Arrays.asList(1,2,3,4,5);
        Collections.sort(n,Comparator.reverseOrder());
        //  Collections.sort(n,(a,b)->b-a);
        System.out.println(n);
    }
}