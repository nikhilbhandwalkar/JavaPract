import java.util.*;
public class DAY_9{
    public static void main(String[] args) {
        // List <String> models = new ArrayList<>();
        // models.add("SHRADDHA ");
        // models.add("Priyanka");
        // models.add("Deepika");
        // models.add("Mrunal");
        // models.add("Tammanah");
        // System.out.println(models);

        //ITERATING VIA ITERATOR {ARRAYLIST}: 
        // Iterator <String> model=models.iterator();
        // while(model.hasNext()){
        //     String ModelsName=model.next();
        //     System.out.println(ModelsName);
        // }
        
        //ITERATING VIA ITERATOR {SETS}:
        Set<Integer> models =new HashSet<>();

        models.add(10);
        models.add(20);
        models.add(30);
        models.add(40);
        models.add(50);
        System.out.println(models);
        
        Iterator<Integer> model = models.iterator();

        while(model.hasNext()){
            int num=model.next();
            if(num== 20){
                model.remove();//removing element 
           }
           
        }

    }
}