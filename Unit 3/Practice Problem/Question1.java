import java.util.*;
import java.util.stream.*;
class Student{
    int id;
    String name;
    int marks;
    Student(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
}
public class Question1 {
    public static void main(String[] args) {
      List<Student> list=Arrays.asList(
        new Student(1,"Harsh",85),
        new Student(2,"Devansh",58),
        new Student(3,"Hemank",75),
        new Student(4,"tiwari",79),
        new Student(5,"Ayush",99)
        );
        List<String> l=list.stream().map(x->x.name).collect(Collectors.toList());
        System.out.println(l);
        // Question 2
        List<Integer> num=Arrays.asList(1,2,50,45,62);
        List<Integer> ans=num.stream().filter(x->x>50).collect(Collectors.toList());
        System.out.println(ans);
        // Question 3
        List<String> l2=list.stream().map(x->x.name).filter(x->x.charAt(0)=='A').collect(Collectors.toList());
        System.out.println(l2);
      // Question 4
       List<String> l3=list.stream().map(x->x.name.toUpperCase()).collect(Collectors.toList());
        System.out.println(l3);
        // Question 5
         List<String> l4=list.stream().map(x->x.name).filter(x->x.length()>5).collect(Collectors.toList());
        System.out.println(l4);
        // Question 6
        List<Integer> l5=num.stream().filter(x->x%3==0).collect(Collectors.toList());
        System.out.println(l5);
        // Question 7
        List<Integer> l6=num.stream().filter(x->x>20).map(x->x*3).collect(Collectors.toList());
        System.out.println(l6);
        //Question 8
        List<String> l7=list.stream().filter(x->x.marks>80).map(x->x.name.toUpperCase()).collect(Collectors.toList());
        System.out.println(l7);
        // Question 9 print distict name in upper case
        List<String> l8=Arrays.asList("tiwari","harsh","aman","hemank","harsh");
        l8.stream().distinct().map(x->x.toUpperCase()).forEach(System.out::println);
        // Question 10 print only first two elements of list
        l8.stream().limit(2).forEach(System.out::println);
        // Question 11 print first two string having size > 5
        l8.stream().filter(x->x.length()>5).limit(2).forEach(System.out::println);
        List<Integer> l9=Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16);
        l9.stream().filter(x->x%2==0).skip(4).forEach(System.out::println);
        // Question 12 count number of string starting from 4
       long n= l8.stream().filter(x->x.charAt(0)=='a').count();
       System.out.println("Number of string = "+n);
       // Question 13 product of all elements
       List<Integer> l10=Arrays.asList(1,2,3,4,5,6);
        l10.stream().reduce((e1,e2)->e1*e2).ifPresent(System.out::println);
        // Question 14 max number in list using reduce
        l10.stream().reduce((e1,e2)->{
            if(e2>e1)
                return e2;
            return e1;
        }).ifPresent(System.out::println);
    //    System.out.println(l10.stream().reduce(0, Integer::max));
        // Question 15 count number of elements in list using reduce
        l10.stream().reduce((e1,e2)->e1+1).ifPresent(System.out::println);
        // Question 16 Sum of all even number
        l10.stream().filter(x->x%2==0).reduce((x,y)->x+y).ifPresent(System.out::println);
        // Question 17 cocatenate all string whose length greater than size 3
        l8.stream().filter(x->x.length()>3).reduce((x,y)->x+y).ifPresent(System.out::println);
        // Question 18 multiply only odd number using reduce
        l10.stream().filter(x->x%2!=0).reduce((x,y)->x*y).ifPresent(System.out::println);
        // Question 19 replace all negative elments with 0 and sum of all elements
        List<Integer> l11=Arrays.asList(-1,-2,-3,0,1,2,3);
        l11.stream().map(x->x<0?0:x).reduce((x,y)->x+y).ifPresent(System.out::println); 
        // Question 20 concatenate all string
        l8.stream().reduce((x,y)->x+y).ifPresent(System.out::println);
        // Question 21 find longest string using reduce
        l8.stream().reduce((x,y)->y.length()>x.length()?y:x).ifPresent(System.out::println); 

       
    }
}
