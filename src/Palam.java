import java.util.*;
class Palam {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        int n = sc.nextInt();
        int temp = n;
        int rev = 0;
        while (n > 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            n = n / 10;
        }
        if (temp == rev)
            System.out.println("Number is palindrome");
        else
            System.out.println("Number is not palindrome");

    }
}