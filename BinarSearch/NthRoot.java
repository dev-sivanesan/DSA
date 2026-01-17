package BinarSearch;

public class NthRoot {
    public static void main(String[] args) {
        int n=27;
        int m=3;
        int mid,low=1,high=n;
        while (low<high) {
            mid=low+(high-low)/2;
            if(Math.pow(mid, m)==n){
                System.out.println(mid);
                return;
            }
            if(Math.pow(mid, m)<n){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        System.out.println(-1);
    }
}
