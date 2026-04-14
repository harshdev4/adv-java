import java.util.*;
import java.util.stream.*;
public class StreamExample{
    public static void main(String[] args) {
        int []arr={1,2,3,5,4,89,43,100};
        // Creation of Stream
        // Method 1
        IntStream s=Arrays.stream(arr);
        s.forEach(x->System.out.println(x));

        // Method 2
        Stream<Integer> s2=Stream.of(2,6,8,34,25);
        s2.forEach(x->System.out.println(x));

        // Method 3
        List<Integer> l=Arrays.asList(45,8,926,70);
        // Stream<Integer> s3=l.stream();
        // s3.forEach(x->System.out.println(x)); 
         // How to print only even no. of s3
         List<Integer> list=l.stream().filter(x->x%2==0).collect(Collectors.toList()); // using this we got mutable list//
        //   List<Integer> list=l.stream().filter(x->x%2==0).toList(); using this we got immutable list
         System.out.println(list);
         // print square of even number
         List<Integer> list1=l.stream().filter(x->x%2==0).map(x->x*x).collect(Collectors.toList());
         System.out.println(list1);
         // print distinct element only
         List<Integer> l2=List.of(1,2,3,4,5,6,7,8,9,0,0,9,8,7,6,5,4,3,2,1);
         l2.stream().distinct().forEach(System.out::println);
         System.out.println("skip 3 elements");
         l2.stream().distinct().skip(3).forEach(System.out::println);
         System.out.println("Limit only four value");
         l2.stream().distinct().limit(5).forEach(System.out::println);
         System.out.println("count the elements of list");
         long size=l2.stream().count();
         System.out.println("size of list is "+size);
         l2.stream().filter(x->x%2==0).limit(3).forEach(System.out::println);
         // Stream to array
         var ar=l2.stream().toArray();
        //  Object ar[]=l2.stream().toArray();
         System.out.println(Arrays.toString(ar));
         // Use of reduce()
         List<Integer> l3=Arrays.asList(10,34,56,34,78);
         // #Method 1
          l3.stream().reduce((e1,e2)->e1+e2).ifPresent(System.out::println);
          //or you can do this also  #Method 2
        //  int ans = l3.stream().reduce(0,(e1,e2)->e1+e2);
        //  System.out.println(ans);
        // or you can this also  #Method 3
        //  Optional ans=l3.stream().reduce((e1,e2)->e1+e2);
        //  System.out.println(ans);

        // Sorted map
        System.out.println("Ascending");
        l3.stream().sorted().forEach(System.out::println);
        // l3.stream().sorted((x,y)->x.compareTo(y)).forEach(System.out::println);
        System.out.println("Descending");
        // l3.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        l3.stream().sorted((x,y)->y.compareTo(x)).forEach(System.out::println);

        // min method
        System.out.println("Minimmum element");
        l3.stream().min((x,y)->x.compareTo(y)).ifPresent(System.out::println);
        System.out.println("Maximum element");
        l3.stream().max((x,y)->x.compareTo(y)).ifPresent(System.out::println);
}
}