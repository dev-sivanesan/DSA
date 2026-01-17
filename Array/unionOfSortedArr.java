package Array;

import java.util.List;

public class unionOfSortedArr {
    public static void main(String[] args) {
        int arr1[]= {1,2,4,5,6};
        int arr2[]= {2,3,5,7};
        int n1=arr1.length;
        int n2=arr2.length;
        int i=0,j=0;
        List<Integer> unionList = new java.util.ArrayList<>();
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                unionList.add(arr1[i]);
                i++;
            }
            else if(arr2[j]<arr1[i]){
                unionList.add(arr2[j]);
                j++;
            }
            else{
                unionList.add(arr1[i]);
                i++;
                j++;
            }
        }
        while(i<n1){
            unionList.add(arr1[i]);
            i++;
        }
        while(j<n2){
            unionList.add(arr2[j]);
            j++;
        }

        System.out.println(unionList.toString());
    }
}
