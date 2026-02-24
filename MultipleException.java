import java.util.Scanner;

public class MultipleException{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        try {

            System.out.println("Enter a X : ");
            int x = sc.nextInt();

            System.out.println("Enter a Y : ");
            int y = sc.nextInt();
            
           int result = x / y;


           int arr [] = {1,2,3,4};
           System.out.println(arr[3]);

           
            String a = null;
            System.out.println(a.length());



        }
        
             catch (ArithmeticException e) {
                // TODO: handle exception
                System.out.println("cannot divide by zero !");
            }

             catch (ArrayIndexOutOfBoundsException e) {
                  // TODO: handle exception
                  System.out.println("Array index is not found ! ");
            }
               catch (NullPointerException e) {
            // TODO: handle exception
            System.out.println("String is null !");
        }

            catch (Exception e) {
                // TODO: handle exception
                System.out.println("INVALID !!");
            }

        }

        

    

    }
    



