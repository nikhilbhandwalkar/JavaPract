import java.util.*;
public class Sum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Number for how much addition u want (n) : ");
        int range=sc.nextInt();
        int sum=0;
        for(int i=1;i<=range;i++){
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
