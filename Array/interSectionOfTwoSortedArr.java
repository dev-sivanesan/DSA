package Array;

import java.util.List;

public class interSectionOfTwoSortedArr {
    public static void main(String[] args) {
        int arr1[]= {1,2,3,4,5,6};
        int arr2[]= {2,4,6,8,10};
        int n1=arr1.length;
        int n2=arr2.length;
        int i=0,j=0;
        List <Integer> intersectionList = new java.util.ArrayList<>();
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                i++;
            }
            else if(arr2[j]<arr1[i]){
                j++;
            }
            else{
                intersectionList.add(arr1[i]);
                i++;
                j++;
            }
        }
        System.out.println(intersectionList.toString());
    }
}