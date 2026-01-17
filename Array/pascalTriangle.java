package Array;

import java.util.ArrayList;
import java.util.List;

public class pascalTriangle {
    public static void main(String[] args) {
        int num=printNum(4, 1); // r-1 C c-1
        System.out.println(num);
        printRow(5); 
        System.out.println();
        printPascal(5);
        List<List<Integer>> ls=new ArrayList<>();
        ls= generatePascal(6);
        for (List<Integer> list : ls) {
           System.out.println(list);
        }

    }

    /*  1
        1 1
        1 2 1
        1 3 3 1
        1 4 6 4 1  
     */
    public static int printNum(int row,int col){
        int ans=1;
        for(int i=0;i<col;i++){
            ans=ans*(row-i);
            ans=ans/(i+1);
        }
        return ans;
    }
    public static void printRow(int row){
        int ans=1;
        System.out.print(ans+" ");
        for(int i=1;i<row;i++){
            ans= ans*(row-i);
            ans= ans/i;
            System.out.print(ans+" ");
        }
    }
    public static void printPascal(int n){
       for(int i=1;i<=n;i++){
        printRow(i);
        System.out.println();
       }
    }   
    public static List<List<Integer>> generatePascal(int rows){
        List<List<Integer>> ls= new ArrayList<>();
        for(int i=1;i<=rows;i++){
            List<Integer> list= new ArrayList<>();
            int ans=1;
            list.add(ans);
            for(int j=1;j<i;j++){
                ans= ans*(i-j);
                ans=ans/j;
                list.add(ans);
            }
            ls.add(list);
        }
        return ls;
    }

}
