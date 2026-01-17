package Array;

import java.util.ArrayList;
import java.util.List;

public class spiralArrr {
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
        spiralOrder(matrix);
        for (Integer integer : spiralOrder(matrix)) {
            System.out.print(integer+" ");
        }
    }
    public static List<Integer> spiralOrder(int[][] a) {
      int left =0, right= a[0].length-1;
      int top=0,bottom=a.length-1;
      List< Integer > ls = new ArrayList<>();
      while(left <=right && top<=bottom){
        for(int i=left;i<=right;i++)
            ls.add(a[top][i]);
        top++;
        for(int i=top;i<=bottom;i++)
            ls.add(a[i][right]);
        right--;

        if(top<=bottom){
            for(int i=right;i>=left;i--)
                ls.add(a[bottom][i]);
            bottom--;
        }
        if(left<=right){
            for(int i=bottom;i>=top;i--)
                ls.add(a[i][left]);
            left++;
        }
      }
      return ls;

    }
}
