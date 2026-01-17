package BinarSearch;

public class minimumInRotArr {
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int left=0, right=arr.length-1;
        int min=Integer.MAX_VALUE;
        while(left<right){
            int mid=left+(right-left)/2;
            if(arr[mid]>arr[left]){
                min=Math.min(min,arr[left]);
                left=mid+1;
            }else{
                min=Math.min(min,arr[mid]);
                right=mid-1;   
            }
        }
        System.out.println(min);
    }
}
