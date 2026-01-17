package BinarSearch;

public class flower {
    public static void main(String[] args) {
        int bloomDay[]={7,7,7,7,12,7,7};
        int m=2;
        int k=3;
        int left=Integer.MAX_VALUE;
        int right=Integer.MIN_VALUE;
        for(int day:bloomDay){
            left=Math.min(left,day);
            right=Math.max(right,day);
        }
        if(m*k>bloomDay.length){
            System.out.println(-1);
            return;
        }
        while(left<right){
            int mid=left+(right-left)/2;
            if(canMake(bloomDay,mid,m,k)){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        System.out.println(left);
    }
    public static boolean canMake(int[] bloomDay,int day,int m,int k){
        int flowers=0;
        int bouquets=0;
        for(int bloom:bloomDay){
            if(bloom<=day){
                flowers++;
            }
            else{
                bouquets+=flowers/k;
                flowers=0;
            }
        }
        bouquets+=flowers/k;
        return bouquets>=m;
    }
}
