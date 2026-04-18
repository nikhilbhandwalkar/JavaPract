import java.util.Stack;
public class DAY5 {
    public static void main(String[] args) {
        // STACK QUESTIONS ---> STACK USES LIFO 
        Stack<String> str=new Stack<>();
        str.push("Nikhil");
        str.push("Sahil");
        str.push("Swastik");
        for(int i=0;i < str.size();i++){
            System.out.println(str.peek( ));
        }
        
    }
}
