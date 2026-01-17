package Array;

public class maxSum {
    public static void main(String[] args) {
        int nums[]={1,2,4,5,-2,5,-2,-4,-4,-4,-1,10};
        int maxSum=Integer.MIN_VALUE;
        int currSum=0;
        int start=0,end=0,s=0;
        for(int i=0;i<nums.length;i++){

            currSum+=nums[i];
            if(currSum>maxSum){
                maxSum=currSum;
                start=s;
                end=i;
            }
            if(currSum<0){
                currSum=0;
                s=i+1;
            }
        }
        System.out.println("Maximum Subarray Sum is: "+maxSum);
        System.out.println("Starting index: "+start);
        System.out.println("Ending index: "+end);
    }
}
