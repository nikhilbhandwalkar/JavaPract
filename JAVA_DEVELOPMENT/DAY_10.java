import java.util.*;
public class DAY_10 {
    public static void main(String[] args) {
        // LISTITERATOR --> FORWARD + BACKWARD 
        List <Integer> lt = new ArrayList<>();
        lt.add(20);
        lt.add(10);

        ListIterator <Integer> ltr =lt.listIterator();
        
        //Traverse the Array :->
        while(ltr.hasNext()){
            
            ltr.add(5);
            ltr.add(60);
            //remove()
            int vars=ltr.next();
            if(vars==60 ){
                ltr.remove();
            }

            
            
            System.out.println(ltr.next());
            System.out.println("-------------------------");
        }
        //Reverse the arraylist elements :->
        while(ltr.hasPrevious()){
            System.out.println(ltr.previous());

        }

    }
}
