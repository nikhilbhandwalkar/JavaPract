public class DAY_1 {
    public static void main(String[] args){
    //1) Linear Search  
        int arr[]={10,20,60,40};
        // for(int i=0;i<arr.length;i++){
        //     System.out.println(arr[i]);
        // }

    //2) FIND MAXIMUM ELEMENT FROM AN ARRAY :
        // int max=arr[0];
        // for(int i=;i<arr.length;i++){
        //     if(arr[i] > max){
        //         max = arr[i];
        //     }
        // }
        // System.out.println(max);

    //3)ADDITION OF ARRAY ELEMENTS :
    // int sum=0;
    // for(int i=0;i<arr.length;i++){
    //      sum=sum+arr[i];

    // }
    // System.out.println(sum);

//4) check sorted array
// boolean isSorted=true;
// for(int i=1;i<arr.length;i++){
//     if(arr[i-1]>arr[i]){
//        isSorted=false;
//        break //for optimization
//     }
// }
// if(isSorted){
//     System.out.println("Array is sorted");
// }
// else{
//     System.out.println("Array is not sorted");
// }

//5) second largest element :

int max=arr[0];
int SecondLargest=arr[0];

for(int i=1;i<arr.length;i++){
    
    if(arr[i] > max ){
        max=arr[i];
    }
    else{

    }

    if (arr[i] > SecondLargest && SecondLargest < max){
        SecondLargest = arr[i];
    }
    
}

System.out.println(SecondLargest);


    }
}
