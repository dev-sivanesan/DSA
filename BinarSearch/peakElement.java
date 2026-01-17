package BinarSearch;

public class peakElement {
    public static void main(String[] args) {
        int nums[]= {1,2,3,4,6,7,8,5,3,2,1};
        int left=0, right=nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<nums[mid+1]){
                left=mid+1;
            }else{
                right=mid;
            }
        }
        System.out.println(nums[left]);
    }
}
