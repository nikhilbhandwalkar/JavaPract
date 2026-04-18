import java.util.*;
public class DAY2 {
    public static void main(String[] args) {
        //INSERT ACCORDING TO THE INDEX : 

         ArrayList<Integer> arr = new ArrayList<> ();
         arr.add(10);
         arr.add(50);
         arr.add(55);
         arr.add(44);
         arr.add(45);
        //  arr.add(2,5);
         System.out.println(arr);

         //DELETING ELEMENT AT MID : 
        int n= (arr.size()- 1)  /2 ;
        arr.remove(n);
        System.out.println(arr);



    }
}
