
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static double add(double a,double b){
        return a+b;
    }
    public static double subtract(double a,double b){
        return a-b;
    }
    public static double multiply(double a,double b){
        return a*b;
    }
    public static String divide(double a,double b){
        if(b==0){
           return "not defined";
        }
        return String.valueOf(a/b);
    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner s = new Scanner(System.in);
        while(true){
            System.out.println("-----------------Calculator Menu--------------- ");
            System.out.println("1. Addition ");
            System.out.println("2. Subtraction ");
            System.out.println("3. Multiplication");
            System.out.println("4. Division ");
            System.out.println("5. Exit ");

            System.out.println("Enter your choice: ");
            int ch = s.nextInt();

            if(ch==5){
                System.out.println("Exiting Calculator");
                break;
            }
            if(ch<1 || ch>4){
                System.out.println("Invalid Choice");
                continue;
            }
            System.out.print("Enter the first number");
            int a = s.nextInt();

            System.out.print("Enter the second number");
            int b = s.nextInt();

            switch (ch) {
                case 1 : System.out.println("Result is "+add(a, b));
                         break;
                case 2 : System.out.println("Result is "+subtract(a, b));
                         break;
                case 3 : System.out.println("Result is "+multiply(a, b));
                         break;
                case 4 : System.out.println("Result is "+divide(a, b));
                         break;
            }

            }
        }

    }
