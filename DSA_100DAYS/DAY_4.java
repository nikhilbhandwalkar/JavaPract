import java.util.HashSet;

public class DAY_4 {
    public static void main(String[] args) {
        // int arr[] = {50,60,40,30,55,0,0,0,55,15,45};

        // int index = 0;

        // Move non-zero elements
        // for(int i = 0; i < arr.length; i++){
        //     if(arr[i] != 0){
        //         arr[index] = arr[i];
        //         index++;
        //     }

        // }
        // for(int i=index ;i<arr.length;i++){
        //     arr[i]=0;
        //     }

        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i] + "  ");
        // } 


        // MISSING NUMBER PROBLEM : 
;


        int arr[] = {64, 66, 67};

        HashSet<Integer> set = new HashSet<>();

        int min = arr[0];
        int max = arr[0];

        // store elements + find min & max
        for(int num : arr) {
            set.add(num);

            if(num < min) min = num;
            if(num > max) max = num;
        }

        // check missing in correct range
        for(int i = min; i <= max; i++) {
            if(!set.contains(i)) {
                System.out.println("Missing number: " + i);
                return;
            }
        }
  

        
    }
}



     

