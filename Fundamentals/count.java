
import java.util.Scanner;

public class count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int count = 0;
        
        
        // Count the number of digits
        while (num > 0) {
            num=num/10;
            count++;
        }
        
        System.out.println("Number of digits in " + num + " is: " + count);
        sc.close();
    }
}