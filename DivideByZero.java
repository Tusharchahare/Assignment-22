import java.util.Scanner;

public class DivideByZero{

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 1st NUmber :");
        int a = sc.nextInt();

        System.out.println("Enter a 2nd Number :");
        int b = sc.nextInt();

        try {
            int Result = a / b ;
            System.out.println("Result" + Result);
        } catch (ArithmeticException e) {
            // TODO: handle exception
             System.out.println("Can not divide by zero !!");
        }


    }
}