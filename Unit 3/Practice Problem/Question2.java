import java.util.*;
class Employee{
    int salary;
    String name;
    Employee(int salary,String name){
        this.salary=salary;
        this.name=name;
    }
} 
class Student{
    int id;
    String name;
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}
public class Question2 {
    public static void main(String[] args) {
        // FILTER AND MAP PRACTICE QUESTION 
        // Question 1 -> Extract only name from student class
        List<Student> l1=Arrays.asList(
        new Student(1,"Harsh"),
        new Student(2,"Devansh"),
        new Student(3,"Hemank"),
        new Student(4,"tiwari"),
        new Student(5,"Ayush")
        );
        l1.stream().map(x->x.name).forEach(System.out::println);

        // Question 2 -> store numbers greater than 50
        List<Integer> l3=Arrays.asList(15,16,65,14,25,35,85,-5,-10);
        List<Integer> l2=l3.stream().filter(x->x>50).toList();
        System.out.println("Elements greater than 50 = "+l2);

        // Question 3 -> filter positive number greater than 20
        l3.stream().filter(x->x>20).forEach(System.out::println);
        List<String> l4=Arrays.asList("Devansh","Harsh","tiwari","Hemank","Ayush");
        // Question 4 -> filter string which starts with 'A'
        l4.stream().filter(x->x.charAt(0)=='A').forEach(System.out::println);

        // Question 5 -> filter string which ends with 'h'
        l4.stream().filter(x->x.charAt(x.length()-1)=='h').forEach(System.out::println);
        
        // Question 6 -> filter positive number
        System.out.println("Positive number");
         l3.stream().filter(x->x>0).forEach(System.out::println);

         // Question 7 -> filter odd number
         System.out.println("Odd number");
          l3.stream().filter(x->x%2!=0).forEach(System.out::println);

          // Question 8 -> filter strings containing A
          l4.stream().filter(x->x.contains("A")).forEach(System.out::println);

          // Question 9 -> filter string whose length greater than 5
          l4.stream().filter(x->x.length()>5).forEach(System.out::println);

          // Question 10 -> filter number divisible by 3
           l3.stream().filter(x->x%3==0).forEach(System.out::println);

           // Question 11 -> convert lowercase into uppercase
           l4.stream().map(x->x.toUpperCase()).forEach(System.out::println);

           // Question 12 -> Add 10 to all elements
            l3.stream().map(x->x+10).forEach(System.out::println);

            // Question 13 -> find the length of each string
            l4.stream().map(x->x.length()).forEach(System.out::println);

            // Question 14 -> Extract first character from each string
            l4.stream().map(x->x.charAt(0)).forEach(System.out::println);

            // Question 15 -> Replace all negative number with 0
            System.out.println("Replacement");
             l3.stream().map(x->x<0?0:x).forEach(System.out::println);

             // Question 16 -> conert each number into its square
             System.out.println("Square:");
              l3.stream().map(x->x*x).forEach(System.out::println);

              // Question 17 -> Doubled of every elements
              System.out.println("Double");
              List<Integer> l5= l3.stream().map(x->x*2).toList();
              System.out.println(l5);

              // Question 18 -> filter number greater than 20 and multiply by 3
               l3.stream().filter(x->x>20).map(x->x*3).forEach(System.out::println);

             // Question 19 -> filter string greater than 4 and covert into uppercase
             l4.stream().filter(x->x.length()>4).map(x->x.toUpperCase()).forEach(System.out::println); 

             // Question 20 -> print name whose salary in greater than 60000
               List<Employee> l6=Arrays.asList(
        new Employee(100000,"Harsh"),
        new Employee(200000,"Devansh"),
        new Employee(300000,"Hemank"),
        new Employee(40000,"tiwari"),
        new Employee(500000,"Ayush")
        );
        l6.stream().filter(x->x.salary>60000).map(x->x.name).forEach(System.out::println);
     }
    
}
