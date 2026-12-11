import java.util.Scanner;

public class TryWithMultipleCatch {
    public static void main(String[] args) {
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);


        System.out.println("Enter element of Array: ");
        try {
            //Taking input array elements
            for (int i = 0; i < arr.length; i++) {
                //arr[i]=sc.nextInt();//it will represented yo /n next line
                arr[i] = Integer.parseInt(sc.nextLine());
            }
            System.out.println("Enter the number: ");
            //arr[i]=sc.nextInt();
            int num=Integer.parseInt(sc.nextLine());

            //Dividing array elements with num
            for(int i=0;i<arr.length;i++){
                arr[i]=arr[i]/num;
            }

            //Printing array elements
             System.out.println("printing os Array Elements");
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
            String str="sivakrishna";
            System.out.println(str.charAt(13));
        }
//        catch (RuntimeException re){
//            System.out.println(re);
//        }

//        catch (Exception e){ invalid because super class not allowed before sub class
//            System.out.println(e);
//        }

        catch(ArrayIndexOutOfBoundsException aiob){
            System.out.println("Error: Trying to Access Invalid index of Array"+aiob);
        }catch(NumberFormatException nfe){
            System.out.println("invalid input. please enter valid input.");
        }catch (StringIndexOutOfBoundsException sie){
            System.out.println("Trying to access invalid index of String" );
        }catch (Exception e){
            System.out.println(e);
        }
        System.out.println("End of main");
    }
}
