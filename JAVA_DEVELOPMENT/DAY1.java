import java.util.ArrayList;

public class DAY1 {

    public static void main(String[] args) {
        ArrayList <String> ref = new ArrayList<>();
        //ADD FUNCTION 
        ref.add("Nikhil");
        ref.add("Sahil");
        ref.add("Vedika");

        ArrayList <Integer> ref1 = new ArrayList<>();
        ref1.add(10);
        ref1.add(20);
        ref1.add(50);
        
        //REMOVE FUNCTION 
        // ref.remove(1);

        //get function
        // String gett= ref.get(0);
        // System.out.println(gett);
        //sizE
        ref.size();

        //accessing Array Elements USING LOOP
        for(int i=0;i<ref.size();i++){
            System.out.println(ref.get(i));
        }

        //REVERSE THE ARRAYLIST : 
        for(int i=ref.size()-1;i>=0;i-- ){
            System.out.println(ref.get(i));
        }
        
        // FINDING SUM : 
        // int sum=ref1.get(0);
        // for (int i=1; i<ref1.size();i++){
        //     sum=sum+ref1.get(i);
        // }
        // System.out.println(sum);

        //FINDING MAX OF THE ARRAYLIST
        
        int max = ref1.get(0);
        for(int i=0;i<ref1.size();i++){

            if(max < ref1.get(i)){
                max=ref1.get(i);
            }
            System.out.println(max);
        }

















    }
}