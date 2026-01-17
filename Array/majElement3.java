package Array;

public class majElement3 {
    public static void main(String[] args) {
        int nums[]= {3,3,1,1,1,2,2,2};
        int count1=0,count2=0;
        int candidate1=Integer.MIN_VALUE, candidate2=Integer.MIN_VALUE;
        for(int num:nums){
            if(count1==0 && num!=candidate2){
                candidate1=num;
                count1=1;
            }
            else if(count2==0 && num!=candidate1){
                candidate2=num;
                count2=1;
            }
            else if(num==candidate1){
                count1++;
            }
            else if(num==candidate2){
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        count1=0;
        count2=0;
        for(int num:nums){
            if(num==candidate1) count1++;
            else if(num==candidate2) count2++;
        }
        int max= nums.length/3;
        if(count1>=max) System.out.println("Majority Element is: "+candidate1);
        if(count2>=max && candidate1!=candidate2) System.out.println("Majority Element is: "+candidate2);
    }
}
