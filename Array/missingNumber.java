package Array;

public class missingNumber {
    public static void main(String[] args) {
        int arr[]= {1,2,4,5,6}; // Array with one missing number from 1 to n
        int n=arr.length;
        int expectedSum=n*(n+1)/2; // Sum of first n natural numbers
        int actualSum=0;
        for(int num : arr){
            actualSum+=num;
        }
        int missingNumber=expectedSum-actualSum;
        System.out.println("The missing number is: "+missingNumber);
    }
    
}
