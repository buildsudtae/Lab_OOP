
import java.util.*;

public class no10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd_number = 0, even_number = 0;
        int num = sc.nextInt();
        while (num != -1) {
            if (num % 2 == 0) {
                even_number += 1;

            } else {
                odd_number += 1;

            }
            num = sc.nextInt();
        }
        System.out.print("Odd number = " + odd_number + " and Even number = " + even_number);
    }
}
