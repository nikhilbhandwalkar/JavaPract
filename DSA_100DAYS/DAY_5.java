public class DAY_5{
    public static void main(String[] args) {
        //MAJORITY ELEMENT 

            // int element[]={1,2,3,5,1,1,1,1,1,5};
            // int n=element.length;
            // int sum=n/2;
            // for(int i=0;i < n ;i++){
            //    int count=0;

            //     for(int j=0; j < n;j++){
            //         if(element[i]==element[j]){
            //             count++;
            //         }
            //     }
                
            //     if(count > sum){
            //         System.out.println("MAJORITY ELEMENT IS : " + element[i]);
            //         return;
            //     }

            //     }

            // checking array is sorted or not4

            int arr[]={10,20,30,40,50,60,80};
            boolean sorted= true;
            for(int i=0;i < arr.length-1; i++){
                if(arr[i]> arr[i+1]){
                    sorted=false;
                    break;
                }
              
                }
                

            
            if(sorted == true){
                    System.out.println("Sorted Array");

                }
                else{
                    System.out.println("Not Sorted Array");
                }
                
            }
    }
