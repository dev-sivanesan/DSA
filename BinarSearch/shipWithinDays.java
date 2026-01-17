package BinarSearch;

public class shipWithinDays {
    public static void main(String[] args) {
        int weights[]={1,2,3,4,5,6,7,8,9,10};
        int days=5;
        int left=Integer.MIN_VALUE;
        int right=0;
        for(int w:weights){
            left=Math.max(left,w);
            right+=w;
        }
        int ans=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(canShip(weights,mid,days)){
                ans=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        System.out.println(ans);
    }
    public static boolean canShip(int weights[],int cap,int days){
        int d=1;
        int sum=0;
        for(int w:weights){
            sum+=w;
            if(sum>cap){
                d++;
                sum=w;
            }
        }
        return d<=days;
    }
}
