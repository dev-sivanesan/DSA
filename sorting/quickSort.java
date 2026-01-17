package sorting;

public class quickSort {
    public static void main(String[] args) {
        int arr[]= {1,2,35,3,5,2,6,35,25,21,3};
        int low=0,high=arr.length-1;
        sort(arr,low,high);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
    public static void sort(int arr[], int low , int high){
        if(low<high){
            int p=partition(arr,low,high);
            sort(arr, low, p-1);
            sort(arr, p+1, high);
        }
    }   
    public static int partition(int arr[], int low,int high){
        int i=low;
        int pivot=arr[high];
        int j=low;
        while (i<=high) {
            if(arr[i]<=pivot){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
            i++;
        }
        return j-1;
    }
}
