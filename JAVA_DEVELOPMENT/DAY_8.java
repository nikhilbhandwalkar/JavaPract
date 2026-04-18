import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class DAY_8 {
    public static void main(String[] args) {
        
        //MAP DATA STRUCTURE

        //HashMap --> USES HASHING
        //NO ORDER MAINTAINED, ONE NULL KEY ALLOWED , FAST PERFORMANCE
        // Map <Integer,String> dict = new HashMap<>();
        // dict.put(108,"Nikhil");
        // dict.put(109,"Sahil");
        // dict.put(100 ,"Aniket");
        // dict.put(104, "Swastik");
        // dict.put(105," Vedika ");
        // dict.put(106, "Shreya");
        // dict.put(107, "Pradnya");
        // dict.put(105,"komal");

        // System.out.println(dict);

        // System.out.println(dict.get(105));//the values get Updated Vedika to Komal

        // dict.remove(105);
        // System.out.println(dict);

        // System.out.println(dict.containsKey(105));
        // System.out.println(dict.containsValue("Pradnya"));

        // System.out.println(dict.size());

        // System.out.println("--------------------------------------------------");
       
        // //LINKED HASHMAP
        // //SLOWER THAN HASHMAP, ALLOWED NULL , KEEP INSERTION ORDER MAINTAINED

        // Map<Integer , String> lh=new LinkedHashMap<>();
        // lh.put(108,"Nikhil");
        // lh.put(109,"Sahil");
        // lh.put(100 ,"Aniket");
        // lh.put(104, "Swastik");
        // lh.put(105," Vedika ");
        // lh.put(106, "Shreya");
        // lh.put(107, "Pradnya");
        // lh.put(105,"komal");

        // System.out.println(lh);

        // System.out.println(lh.get(105));//the values get Updated Vedika to Komal

        // lh.remove(105);
        // System.out.println(lh);

        // System.out.println(lh.containsKey(105));
        // System.out.println(lh.containsValue("Pradnya"));

        // System.out.println(lh.size());

        Map<Integer , String> tm= new TreeMap<>();
        tm.put(108,"Nikhil");
        tm.put(109,"Sahil");
        tm.put(100 ,"Aniket");
        tm.put(104, "Swastik");
        tm.put(105," Vedika ");
        tm.put(106, "Shreya");
        tm.put(107, "Pradnya");
        tm.put(105,"komal");

        System.out.println(tm);

        System.out.println(tm.get(105));//the values get Updated Vedika to Komal

        tm.remove(105);
        System.out.println(tm);

        System.out.println(tm.containsKey(105));
        System.out.println(tm.containsValue("Pradnya"));
        System.out.println(tm.size());


    }
}

        
    
