package BinarSearch;

public class lowerbound {
    public static void main(String[] args) {
        int nums[]={1,3,5,6};
        int target=4;
        int left=0, right=nums.length;
        int ans=right;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]>=target){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        System.out.println(ans);
    }
}
