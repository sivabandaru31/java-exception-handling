import java.util.Scanner;

public class ExceptionAndErrorsDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            String str = null;
            System.out.println(str.length());
        }catch(Exception e){
           // throw new RuntimeException(e);
            System.out.println(e);
        }

//        try {
//            System.out.println("enter the first number: ");
//            int num1 = sc.nextInt();
//            System.out.println("Enter second number: ");
//            int num2 = sc.nextInt();
//            int result = num1 / num2;
//            System.out.println(result);
//
//        }catch(ArithmeticException ae){
//            System.out.println("num2 can't be negative or 0"+ae);
//        }
        //System.out.println("exit from main");
    }
}
