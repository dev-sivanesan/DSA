package Array;

import java.util.HashMap;

public class twoSum {
    public static void main(String[] args) {
        int nums[]= {2,11,15,17,23};
        int target=19;
        int i=0,j=nums.length-1;
        int sum=0;
        while(i<j){
            sum=nums[i]+nums[j];
            if(sum<target)
                i++;
            else if(sum>target)
                j--;
            if(sum==target){
                System.out.println("Indices are: "+i+" "+j);
                break;
            }
        }
        for(int index: twoSum2(nums, target)){
            System.out.println(index);
        }

    }
    public int[] twoSum1(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int sum=target-nums[i];
            if(map.containsKey(sum)){
                return new int[]{map.get(sum),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
    public static int[] twoSum2(int[] nums, int target) {
        for(int i=1;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                if(nums[j]+nums[j-i]==target) return new int[]{j,j-i};
            }
        }
        return new int[]{-1,-1};
    }
}
