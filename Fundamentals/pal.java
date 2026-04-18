import java.util.*;
public class pal {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value for check fibonacci : ");
        int num=sc.nextInt();
        int previous=0;
        int current=1;
        int res=0;
        // System.out.print(previous+ " ");
        // System.out.print(current + " ");
        for(int i=2;i<num;i++){
            res=current+previous;
            previous=current;
            current=res;
            
            

        }
        System.out.print(res + " ");

    }
}