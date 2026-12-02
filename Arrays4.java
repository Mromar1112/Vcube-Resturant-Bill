
public class Arrays4 {
    public static void main(String[] args) {

        // Declare array
        int arr[] = {23, 45, 67};

        // Reverse each element
        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];
            int rev = 0;

            while (num > 0) {

                int digit = num % 10;

                rev = rev * 10 + digit;

                num = num / 10;
            }

            arr[i] = rev;
        }

        // Print reversed array
        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i]);

            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
