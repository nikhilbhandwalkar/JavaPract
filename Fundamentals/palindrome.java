public class palindrome {
    public static void main(String[] args) {
        int num=616;
        int res=0;
        int number=num;
        while(number>0){
            int rem=number%10;
            res=res*10 + rem;
           number =number/10;
        }
        if(num==res){
            System.out.println("THE NUMBER IS PALINDROME : "+ num);
        }
        else{
            System.out.println("THE NUMBER IS NOT PALINDROME");
        }
    }
} 
