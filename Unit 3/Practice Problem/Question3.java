import java.util.*;
class Student{
    int id;
    String name;
    int attendance;
    String result ;
    Student(int id,String name,int attendance,String result){
        this.id=id;
        this.name=name;
        this.attendance=attendance;
        this.result=result;
    }
}
public class Question3{
    public static void main(String[] args) {
        // Question 1 -> 
        List<Student> l1=Arrays.asList(
            new Student(1, "Devansh", 75,"pass"),
            new Student(2, "Harsh", 65,"fail"),
            new Student(3, "Hemank", 55,"pass"),
            new Student(4, "Hemant", 85,"pass"),
            new Student(5, "tiwari", 95,"fail")
        );
      List<String> l2=  l1.stream().filter(x->x.attendance>60&&x.result=="pass").map(x->x.name).toList();
      System.out.println("Pass = "+l2);
       List<String> l3=  l1.stream().filter(x->x.attendance>60&&x.result=="fail").map(x->x.name).toList();
      System.out.println("Fail = "+l3);

      // Question 2
      List<Integer> l4=Arrays.asList(1,2,3,4,5,6,7,8,9,52,5,45,89,98,2,5,8,-8,-2,-1,-5);
      long n=l4.stream().filter(x->x>50).count();
      System.out.println("count = "+n);

      // Question 3
      System.out.println("Square of even number");
      l4.stream().filter(x->x%2==0).map(x->x*x).forEach(System.out::println);

      // Question 4
      System.out.println("Sum of double of all odd number");
      l4.stream().filter(x->x%2!=0).map(x->2*x).reduce((a,b)->a+b).ifPresent(System.out::println);

      // Question 5
      List<String> l5=Arrays.asList("Ayush","Ayu","Aman","Anant","Akash","Harsh","tiwari");
      l5.stream().filter(x->x.startsWith("A")).sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

      // Question 6
      System.out.println("dstinct number in descending order");
        l4.stream().distinct().sorted(Comparator.reverseOrder()).forEach(System.out::println);

    // Question 7
    System.out.println("Max Element after all operation");
    l4.stream().distinct().filter(x->x%2==0).map(x->x*x).sorted().max((x,y)->x.compareTo(y)).ifPresent(System.out::println);
    System.out.println("Min Element after all operation");
    l4.stream().distinct().filter(x->x%2==0).map(x->x*x).sorted().max((x,y)->y.compareTo(x)).ifPresent(System.out::println);

    // Question 8
        System.out.println("Product of all positive number");
        l4.stream().filter(x->x>0).reduce((a,b)->a*b).ifPresent(System.out::println);

    // Question 9
    long p=l5.stream().distinct().map(x->x.toLowerCase()).filter(x->x.length()>5).count();
    System.out.println("count="+p);

    // Question 10
    System.out.print("Result =");
    l4.stream().distinct().filter(x->x%2==0).map(x->x*x).reduce((a,b)->a+b).ifPresent(System.out::println);

    //Question 12


    }
}