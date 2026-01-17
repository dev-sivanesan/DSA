package Math;

import java.util.ArrayList;
import java.util.List;

public class maths {
    public static void main(String[] args) {
        int num=31;
        System.out.println(countDigits(num));
        System.out.println(reverseNum(1534236469));
        System.out.println(palindrome(num));
        System.out.println(Armstrong(num));
        divisors(num);
        prime(num);
        System.out.println("\nGCD: "+gcd(5,98));
        
    }

    public static int countDigits(int num){    //O(log n)
        int count=0;
        while (num>0) {
            num =num /10;
            count++;
        }
        return count;
    }
    public static long reverseNum(int num){   //O(log n)
        long rev=0;
        int rem=0;

        while (num>0) {
            rem=num%10;
            rev= rev*10+  Math.abs(rem);
            num=num/10;
        }
        return rem>0?rev: rev*-1;
    }

    public static boolean palindrome(int num){ //O(log n)
        int rev=0;
        int temp=num;
        int rem;
        while (num>0) {
            rem=num%10;
            rev= rev*10+ rem;
            num=num/10;
        }
        System.out.println(Math.abs(-9));
        return rev==temp;
    }

    public static boolean Armstrong(int num){ // O(log n)
        int rev=0;
        int temp=num;
        int rem;
        while (num>0) {
            rem=num%10;
            rev= (int)Math.pow(rem,3)+ rev;
            num=num/10;
        }
        return rev==temp;
    }

    public static void  divisors(int num){  // O(sqrt(n) + k log k + k) where k is number of divisors
                                            // O(sqrt(n)) to find divisors, O(k log k) to sort them, O(k) to print them
                                            // Overall complexity is dominated by O(sqrt(n) log n)  since k < = sqrt(n)
        List<Integer> lis= new ArrayList<>();
        for (int i = 1; i*i <=num; i++) { //O(sqrt(n))
            if (num%i==0) {
                lis.add(i);
                if (num/i !=i) {
                    lis.add(num/i);
                }
            }
        }
        lis.sort(Integer::compareTo); // O(k log k) where k is number of divisors
        for (Integer integer : lis) {   //O(k)
            System.out.print(integer+" "); 
        }
        return;
    } 
    public static void prime(int num){  
        int count=0;
        for (int i = 1; i*i <=num; i++) {
            if (num%i==0) {
                count++;
                if (num/i !=i) {
                    count++;
                }
            }
        }
        if (count==2) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
    public static int gcd(int a, int b){ // O(log min(a,b))
       while (b!=0) {
        int temp=b;
        b=a%b;
        a=temp;
       }
       return a;

    }
}
