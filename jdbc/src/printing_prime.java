import java.util.*;

public class printing_prime    {
    public static void main(String[] args) {



    System.out.println("Enter the  Limiting number : ");
    Scanner sc = new Scanner(System.in);
    int input = sc.nextInt();
    System.out.println("Here's your list of prime numbers");
    for (int i = 2; i < input; i++) {

        boolean Isprime = true;
        for (int j = 2; j <= Math.sqrt(i); j++) {
            if (i % j == 0) {
                Isprime = false;
            }
        }
        if (Isprime) {
            System.out.println(" " + i);
        }
    }

    System.out.println("<- By HusH ->");
}
}
