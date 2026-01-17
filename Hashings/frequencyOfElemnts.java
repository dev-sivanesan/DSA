package Hashings;

import java.util.*;

public class frequencyOfElemnts {
    public static void main(String[] args) {
     
        int[] arr= {1,2,3,3,2};
        List<List<Integer>> result =countFrequencies(arr);
        System.out.println(result);

    }
    public static List<List<Integer>> countFrequencies(int[] nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int i : nums) {
            frequencyMap.put(i, frequencyMap.getOrDefault(i,0)+1);            
        }
        List<List<Integer>> list= new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry: frequencyMap.entrySet()){
            list.add(Arrays.asList(entry.getKey(),entry.getValue()));
        }
        return list;
    }

    
}