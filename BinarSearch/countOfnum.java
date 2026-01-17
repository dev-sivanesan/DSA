package BinarSearch;

public class countOfnum {
    public static void main(String[] args) {
        int nums[]={1,2,2,2,3,4,5};
        int target=2;
        int left=0, right=nums.length-1;
        int first=-1, last=-1;
        //first occurence
        while(left<=right){ 
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                first=mid;
                right=mid-1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        //last occurence
        left=0; right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                last=mid;
                left=mid+1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        int count=last-first+1;
        System.out.println("Count of "+target+" is: "+count);
    }
}
