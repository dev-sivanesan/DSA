package Array;

public class subArrSum {
    public static void main(String[] args) {
        int arr[]= {1,2,-3,-2,2,3,4,6,2,1,1,6,2,2};
        int k=3;
        int left=0,right=0;
        int maxx=0,sum=arr[0];
        while (right<arr.length) {
            while(left<=right && sum>k){
                sum-=arr[left];
                left++;
            }
            if (sum==k) {
                maxx=Math.max(maxx, right-left+1);
            }  
            right++;
            if (right<arr.length) {
                sum+=arr[right];
            }
    }
    System.out.println(maxx);
    }
}
