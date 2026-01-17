package BinarSearch;

public class ocuurance {
    public static void main(String[] args) {
        int nums[]={5,7,7,8,8,10};
        int target=8;
        int first=-1, last=-1;
        //first occurence
        int left=0, right=nums.length-1;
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
        System.out.println("First Occurrence: "+first);
        System.out.println("Last Occurrence: "+last);
    }
}
