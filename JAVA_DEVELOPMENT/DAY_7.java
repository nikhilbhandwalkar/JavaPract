import java.util.Set;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
public class DAY_7 {
    public static void main(String[] args) {
        // HASHSET  : 
    //     Set <Integer> set=new  HashSet<>();
    //     set.add(50);
    //     set.add(40);
    //     set.add(70);
    //     set.add(20);
    //     set.add(10);
    //     set.add(90);
    //     set.add(45);
    //     System.out.println(set);
    //     System.out.println("--------------------------------------------------");

    //    System.out.println(set.remove(10));
    //    System.out.println(set);
    //    System.out.println("--------------------------------------------------");
    // //CONTAINS RETURN BOOLEAN VALUE IF PRESENT THEN TRUE IF NOT THEN FALSE :
    //    System.out.println(set.contains(50));

       //LINKEDHASHSET :
       //KEEP INSERTION ORDER BUT SLOWER THAN HASHMAP
       
    //    Set <Integer> ls=new LinkedHashSet<>();
    //    //add operation
    //     ls.add(50);
    //     ls.add(40);
    //     ls.add(70);
    //     ls.add(20);
    //     ls.add(10);
    //     ls.add(90);
    //     ls.add(45);
    //     System.out.println(ls);
    //     System.out.println("--------------------------------------------------");

    //     //remove operation
    //     ls.remove(45);
    //     System.out.println(ls);
    //     System.out.println("--------------------------------------------------");

    //     //contains
    //     System.out.println(ls.contains(45));  
    //     System.out.println("--------------------------------------------------");
      

    //     //size 

    //     System.out.println(ls.size());
    //     System.out.println("--------------------------------------------------");

    //     //Isempty
    //     System.out.println(ls.isEmpty());
    //     System.out.println("--------------------------------------------------");


    //     //clear
    //     ls.clear();
    //     System.out.println(ls);

    //     System.out.println("--------------------------------------------------");

    //     System.out.println(ls.isEmpty());

    //TREESET : --> Sort the data , slower than linkedhashmap 
    Set <Integer> ts=new TreeSet<>();
        //add operation
        ts.add(50);
        ts.add(40);
        ts.add(70);
        ts.add(20);
        ts.add(10);
        ts.add(90);
        ts.add(45);
        System.out.println(ts);
        System.out.println("--------------------------------------------------");

        //remove operation
        ts.remove(45);
        System.out.println(ts);
        System.out.println("--------------------------------------------------");

        //contains
        System.out.println(ts.contains(45));  
        System.out.println("--------------------------------------------------");
      

        //size 

        System.out.println(ts.size());
        System.out.println("--------------------------------------------------");

        //Isempty
        System.out.println(ts.isEmpty());
        System.out.println("--------------------------------------------------");


        //clear
        ts.clear();
        System.out.println(ts);

        System.out.println("--------------------------------------------------");

        System.out.println(ts.isEmpty());






    }
}
