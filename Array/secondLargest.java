package Array;

public class secondLargest {
    public static void main(String[] args) {
        int arr[]= {1,2,35,3,5,2,6,35,25,21,3};
        int firstLargest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>firstLargest){
                secondLargest=firstLargest;
                firstLargest=arr[i];
            }
            else if(arr[i]>secondLargest && arr[i]!=firstLargest){
                secondLargest=arr[i];
            }
        }
        System.out.println("Second Largest element is: "+secondLargest);
    }
}
