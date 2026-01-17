package BinarSearch;

public class banannas {
    public static void main(String[] args) {
        int piles[]={3,6,7,11};
        int h=8;
        int left=1, right=Integer.MIN_VALUE;
        for(int p:piles){
            right=Math.max(right,p);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            int totalHours=0;
            for(int p:piles){
                totalHours+=Math.ceil((double)p/mid);
            }
            if(totalHours<=h){
                right=mid;
            }else{
                left=mid+1;
            }
        }
    }
}
