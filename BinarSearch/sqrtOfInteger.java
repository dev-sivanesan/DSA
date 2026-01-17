package BinarSearch;

public class sqrtOfInteger {
    public static void main(String[] args) {
        int num=28;
        int mid;
        int low=1,high=num;
        while (low<=high) {
           mid=low+(high-low)/2;
           if(mid*mid<=num){
            low=mid+1;
           }
           else{
            high=mid-1;
            }
        }
    System.out.println(high);
    }
}
