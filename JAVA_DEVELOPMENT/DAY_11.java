public class DAY_11 {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};

        // System.out.println(arr[6]); // this line gives ArrayIndexOutOfBoundException 

        // for avoid that exception we re using try - catch block 
        try{
            int res=8/0;        
        }catch(ArithmeticException e){
            System.out.println("You're trying to divide by zero");
        }

        try{
            System.out.println(arr[6]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ARRAY OUT OF BOUND please try different");
        }

        System.out.println("END OF CODE");
     





    }
}
