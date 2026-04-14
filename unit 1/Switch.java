import java.util.Scanner;
public class Switch {
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String c1=sc.next();
      char c=c1.charAt(0);
      int num1=sc.nextInt();
      int num2=sc.nextInt();
      int result=switch(c){
          case '+'-> num1+num2;
          case '-'->(num1>num2) ? (num1-num2) : (num2-num1);
          case '*'->(num1*num2);
          case '/'->  (num2==0) ? -1: (num1/num2);
        default-> -1;
      };
      System.out.println(result);
      String day="monday";
      int letters=switch(day){
        case "monday","sunday","friday" -> 6;
        case "thursday","saturday" -> 8;
        case "wednesday" -> 9;
        case "tuesday" -> 7;
        default -> -1;
      };
      System.out.println("Number of letters: " + letters); 
    }
}

