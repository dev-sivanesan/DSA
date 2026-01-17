package sorting;

public class selectionSort {
    public static void main(String[] args) {
        int arr[]={13,46,24,52,20,9};
        sort(arr);
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }   
    //time complexity 
    // n +n-1 + n-2 +n-3 + ... +2 ==> 1+2+3+..+n ==> n(n+1)/2  ==> n^2/2 +n/2  == > n^2 ==>O(n^2) 
    static void sort(int arr[]){    
        int min;
        for(int i=0; i<=arr.length-2;i++){
            min=i;
            for (int j = i; j <= arr.length-1; j++) {
                if(arr[j]<arr[min])
                    min=j;
            }
            swap(arr,i,min);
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
