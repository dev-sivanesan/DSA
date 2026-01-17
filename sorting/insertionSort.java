package sorting;

public class insertionSort {
   public static void main(String[] args) {
        int arr[]={13,46,24,52,20,9};
        sort(arr);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }   
    //time complexity 
    // worst and average casse n +n-1 + n-2 +n-3 + ... +2 ==> 1+2+3+..+n ==> n(n+1)/2  ==> n^2/2 +n/2  == > n^2 ==>O(n^2) 
    //best case is O(n)
    static void sort(int arr[]){    
        int j;
        for(int i=0; i<=arr.length-1;i++){
            j=i;
            while (j>0 && arr[j-1]>arr[j]) {
                swap(arr, j, j-1);
                j--;
            }
        }
        return ;
    }

    static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return ;
    }
}
