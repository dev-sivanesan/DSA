package sorting;

public class bubbleSort {
    public static void main(String[] args) {
        int arr[]={13,46,24,52,20,9};
        sort(arr);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
    static void sort(int arr[]){
        boolean isSwap=false;
        for(int i=arr.length-1;i>=0;i--){
            isSwap=false;
            for (int j = 0; j <=i-1; j++) {
                if(arr[j]>arr[j+1]){
                    swap(arr, j, j+1);
                    isSwap=true;
                }
            }
            if(isSwap==false) break;
         }
        return;
    }
    //time complexity 
    // n +n-1 + n-2 +n-3 + ... +2 ==> 1+2+3+..+n ==> n(n+1)/2  ==> n^2/2 +n/2  == > n^2 ==>O(n^2) 
    //best case is O(n)
    static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return ;
    }

}