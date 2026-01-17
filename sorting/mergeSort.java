package sorting;
public class mergeSort {
    public static void main(String[] args) {
       int arr[] ={3,1,2,1,4,5,6,8,3};
       int low=0, high=arr.length-1;
       sort(arr,low,high);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }   
    //time complexity 
    // n +n-1 + n-2 +n-3 + ... +2 ==> 1+2+3+..+n ==> n(n+1)/2  ==> n^2/2 +n/2  == > n^2 ==>O(n^2) 
    static void sort(int arr[],int low, int high){    
       if(low>=high ) return;
       int mid= low +(high-low) /2;
       sort(arr,low,mid);
       sort(arr, mid+1, high);
       merge(arr,low,mid,high);
    }
    static void merge(int arr[],int low,int mid,int high){
        int temp[]= new int[arr.length];
        int i=0;
        int left= low;
        int right=mid+1;
        while (left<=mid && right<=high) {
            if(arr[left]<arr[right]){
                temp[i++]=arr[left++];
            }
            else {
                temp[i++]=arr[right++];
            }
        }
        while (left<=mid) {
            temp[i++]=arr[left++];
        }
        while (right<=high) {
            temp[i++]=arr[right++];
        }
        for(int j=low;j<=high;j++){
            arr[j]=temp[j-low];
        }
    }
    
}
