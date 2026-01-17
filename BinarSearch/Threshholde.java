package BinarSearch;


public class Threshholde {
    public static void main(String[] args) {
        int nums[] ={1,2,5,9};
        int th=6;
        int low=1,high=nums[0];
        for(int i=1;i< nums.length;i++){
            high=Math.max(high,nums[i]);
        }
        System.out.println(high);
        int ans=-1;
        int mid;
        while(low<=high){
            mid=low+(high-low)/2;
            if(isPossible(nums,mid,th)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        System.out.println(ans);
    }
    public static boolean isPossible(int nums[],int mid,int th){
        int sum=0;
        for(int i=0;i< nums.length;i++){
                sum+= Math.ceilDiv(nums[i], mid);
        }
        System.out.println(sum+" "+mid);
        return sum<=th;
    }
}
