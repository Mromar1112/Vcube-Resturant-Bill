//Check whether a number is a Neon Number
//Logic:
//A Neon Number is a number where the sum of the digits of its square equals the original number.
//Example:
//Number = 9
//Square = 9 × 9 = 81
//Sum of digits = 8 + 1 = 9
//Original number = 9
//Therefore, 9 is a Neon Number.
//****************************************************************************************************************************************/
import java.util.Scanner;
public class Arrays2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an number =");
        int num = sc.nextInt();
        int square=num*num;
        int sum=0;
        while(square>0){
            int digit = square % 10;
            sum = sum+digit;
            square = square / 10;

        }
        if(sum == num){
        System.out.println("its an neon num");
        }else{
            System.out.println("not neon numm");
        }

        sc.close();
    }
}