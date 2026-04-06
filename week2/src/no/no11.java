import java.util.*;
public class no11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your money : ");
        double deposit = sc.nextDouble();
        sc.nextLine();
        System.out.println("Input your account type(Please type A B C or X in uppercase) : ");
        char type = sc.nextLine().charAt(0);
        double all = 0;
        if (type == 'A'){
            all = deposit*1.015;
        } else if (type == 'B'){
            all = deposit*1.02;
        } else if (type == 'C'){
            all = deposit*1.015;
        } else if (type == 'X'){
            all = deposit*1.05;
        }
        System.out.println("Your total money in one year = "+ Math.round(all));
        sc.close();
    }
}
