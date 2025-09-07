import java.util.Scanner;

public class checking_prime {
    public static void main(String[] args) {
        System.out.println("Enter Your Number :");

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (number == 1 || number == 0) {
            System.out.println("The number is composite :");
        }
        for (int i = 2; i < Math.sqrt(number); i++) {

             if (number % i == 0) {
                System.out.println("The number is composite :");
                break;
            }  else {
                System.out.println("The number is prime :");

            }
        }
        System.out.println("By HusH");
    }
}
