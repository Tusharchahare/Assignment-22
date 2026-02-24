import java.util.Scanner;

public class TryCatchFinallyBlock {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        try {
            System.out.println("enter a first number : ");
             int a = sc.nextInt();

             System.out.println("Enter a second number : ");
             int b = sc.nextInt();
             

             int result = a / b ;

             System.out.println("result " +result);


        } catch (ArithmeticException e) {
            // TODO: handle exception
            System.out.println(" connot divied by zero !");
        }

        finally{
            System.out.println("finally Block is execute !");
        }


    }



}
