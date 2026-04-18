public class DAY_6 {

    public static void main(String[] args) {
        // int stocks []={100,20,30,40,80,5,};
        // int buy=stocks[0];
        // int maxprofit=0;
        // for(int i=1;i<stocks.length;i++){
        // int profit = stocks[i] - buy ;

        // if(profit>maxprofit){
        // maxprofit=profit;
        // }

        // if(stocks[i]<buy){
        // buy=stocks[i];
        // }
        // }
        // System.out.println(maxprofit);

        // KADANE'S ALGORITHM PROBLEM

        // int arr[] ={ -1 , -4 ,-3 ,-8};
        // int sum=0;
        // int maxSum=arr[0];
        // for(int i=0; i<arr.length;i++){
        // sum=sum+arr[i];

        // if(sum> maxSum){
        // maxSum=sum;
        // }

        // if(sum < 0){
        // sum=0;
        // }
        // }

        // System.out.println(maxSum);

        // PREFIX SUM

        // int arr[]={55,58,41,22,230};
        // int PrefixSum[]=new int [arr.length];
        // int sum=0;
        // for(int i=0;i<arr.length;i++){
        // sum=sum+arr[i];
        // PrefixSum[i]=sum;
        // }
        // for(int i=0;i<PrefixSum.length;i++){
        // System.out.println(PrefixSum[i]);

        // }

        // BINARY SEARCH : -> DIVIDE BY HALF OF THE ARRAY
        // question find the target 88 by linear approach
        // int arr[]={20,30,40,50,60,70,88};
        // int target=88;
        // int index=-1;
        // boolean getTarget=false;
        // for(int i=0;i<arr.length;i++){
        // if(target==arr[i]){
        // getTarget=true;
        // index=i;
        // break; // optimization

        // }

        // }
        // if(getTarget){
        // System.out.println("Element found at :" + index);
        // }
        // else{
        // System.out.println("ELement not found");
        // }

        // question find the target by binary approach

        int arr[] = { 10, 20, 30, 40, 50, 60, 70 };
        int start = 0;
        int end = arr.length - 1;
        int target=30;

        while (start <= end) {

            int mid = (start + end) / 2;
            if (target == arr[mid]) {
                System.out.println("target found at : " + mid);
                break;
            }
            else if (target > arr[mid]) {
                start = mid + 1;
            }
            else if (target < arr[mid]) {
                end = mid - 1;
            }

        }
        

    }
}