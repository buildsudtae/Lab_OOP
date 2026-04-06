import java.util.*;
public class no12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please insert your name : ");
        String name = sc.nextLine();
        System.out.println("Please insert your age : ");
        int age = sc.nextInt();
        System.out.println("Please insert number of working days : ");
        int numday1 = sc.nextInt();
        System.out.println("Please insert number of absent days : ");
        int numday2 = sc.nextInt();
        System.out.println("Please insert your body weight : ");
        double weight = sc.nextDouble();
        double salary = 0,bonus = 0;
        if (age >= 21 && age <= 30) {
            salary = (numday1 * 300) - (numday2 * 50);
        } else if (age >= 31 && age <= 40) {
            salary = (numday1 * 500) - (numday2 * 50);
        } else if (age >= 41 && age <= 50) {
            salary = (numday1 * 1000) - (numday2 * 25);
        } else if (age >= 51 && age <= 60) {
            salary = numday1 * 3000;
        }
        
        if (weight >= 10 && weight <= 60) {
            bonus = 5000;
        } else if (weight >= 61 && weight <= 90) {
            bonus = 5000 - ((weight - 60) * 10);
        }
        System.out.println("Hi, "+name);
        System.out.println("Your salary is "+Math.round(salary)+" Baht");
        System.out.println("Your salary and bonus is " + Math.round(bonus + salary) + " Baht");
        sc.close();
    }
}
