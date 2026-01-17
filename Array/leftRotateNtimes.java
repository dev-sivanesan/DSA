package Array;

public class leftRotateNtimes {
    public static void main(String[] args) { // O(n) time complexity and O(1) space complexity
        int arr[]= {1,2,3,4,5,6,7,8,9};
        int n=3; // Number of times to rotate
        int length=arr.length;
        n=n%length; // In case n is greater than array length
        reverse(arr,0,n-1);
        reverse(arr,n,length-1);
        reverse(arr,0,length-1);
        System.out.println("Array after left rotation by "+n+" times:");
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
        static void reverse(int arr[], int start, int end){
            while(start<end){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
    }
}
