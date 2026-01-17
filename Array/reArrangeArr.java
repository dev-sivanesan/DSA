package Array;

public class reArrangeArr {
    public static void main(String[] args) {
        int nums[]= {-1,2,-3,4,5,-6,7,-8};
        int n=nums.length;
        int temp[]=new int[n];
        int negIndex=1;
        int posIndex=0;
        for(int i=0;i<n;i++){
            if(nums[i]>=0){
                temp[posIndex]=nums[i];
                posIndex+=2;
            }
            else{
                temp[negIndex]=nums[i];
                negIndex+=2;
            }
        }
        for(int i=0;i<n;i++){
            nums[i]=temp[i];
        }
        for(int i:nums){
            System.out.print(i+" ");
        }

    }
}