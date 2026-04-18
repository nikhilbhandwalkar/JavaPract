public class fibonacci {
    public static void main(String[] args) {
        int range=5;
        int current=1;
        int previous=0;
       System.out.print(previous + " ");
       System.out.print(current + " ");
       int res=0;
        for(int i=2;i<range;i++){
            res=current + previous;
            previous=current;
            current=res;
            
            System.out.print(" ");
            System.out.print(res );
        }
        
        
    }
}
