package Array;

public class remvZeroToEnd {
    public static void main(String[] args) {
        int arr[]= {1,0,2,0,0,3,4,0,5};
        int n=arr.length;
        int j=0;
        for (int i = 0; i < n; i++) {
            if(arr[i]!=0){
                arr[j++]=arr[i];
            }
        }
        while(j<n){
            arr[j++]=0;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
