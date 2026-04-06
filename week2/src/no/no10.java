import java.util.*;
public class no10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextDouble();
        if (salary > 50000){
            System.out.println(0.10 * salary);
        } else {
            System.out.println(0.05 * salary);
        }
        sc.close();
    }
    
}
