import java.util.LinkedList;
public class DAY3 {
    public static void main(String[] args) {
        //ALL ABOUT LINKEDLIST
        LinkedList <Integer> l1=new LinkedList<>();
        l1.add(250);
        l1.add(300);
        l1.add(52);
        l1.add(5656);
        l1.addFirst(01);
        l1.addLast(20000);
        System.out.println(l1);

        //REVERSE THE LINKED LIST
        for(int i=l1.size()-1 ; i >=0;i--){
            System.out.println(l1.get(i));
        }

    }
}
