public class Second_Largest {
    public static void main(String[] args) {
        int num=85486;
        int max=0;
        int SecondLargest=0;
        while(num>0){
            int rem=num%10;
            if(max<rem){
                max=rem;
            }
            if(SecondLargest<rem && SecondLargest< max){
                SecondLargest=rem;
                
        }
            num=num/10;

        }
        System.out.println("Second Largest Element is : ");
        
        
        System.out.println(max);
    }


}
