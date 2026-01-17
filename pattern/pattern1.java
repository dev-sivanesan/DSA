
public class pattern1 {
    public static void main(String[] args) {
        int n=5;
        
// Dynamic Programming
// Greedy Algorithms
// Backtracking
// Tree
// Graph
// Mapping Concepts
// Array manipulation
// String manipulation
// Stack
// Queue
// Bit Mapping and Hashing
// Recursion and Heap
// Divide and Conquer
        // pat1(n);
        // pat2(n);
        // pat3(n);
        // pat4(n);
        // pat5(n);
        // pat6(n);
        // pat7(n);
        // pat8(n);
        // pat9(n);
        // pat10(n);
        // pat11(n);
        //pat12(n);
        // pat13(n);
        // pat14(n);
        // pat15(n);
        // pat16(n);
        // pat17(n);
        // pat18(n);
        // pat19(n);
        // pat20(n);
        // pat21(n);
        pat22(n);
    }
    static void pat1(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pat2(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pat3(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pat4(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
     
    static void pat5(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pat6(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pat7(int n){
        for(int i=0;i<=n-1;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*i+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void pat8(int n){
       for(int i=0;i<=n-1;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<(2*(n-i)-1);j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    static void pat9(int n){
        for(int i=1;i<=(2*n-1);i++){
            int star=i;
            if(i>n) star=2*n-i;
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pat10(int n){
        int start=1;
        for(int i=1;i<=n;i++){
            if(i%2==0) start=0;
            else start=1;
            for(int j=1;j<=i;j++){
                System.out.print(start);
                start=1-start;
            }
            System.out.println();
        }
    }
    static void pat11(int n){
        for(int i=1;i<=n;i++){
           int space= 2*(n-i);
           for(int j=1;j<=i;j++){
            System.out.print(j);
           }
           for(int j=1;j<=space;j++){
            System.out.print(" ");
           }
           for(int j=i;j>=1;j--){
            System.out.print(j);
           }
           System.out.println();
        }
    }
    static void pat12(int n){
        int num=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num++ +" ");
            }
            System.out.println();
        }
    }
    static void pat13(int n){
        for(int i=1;i<=n;i++){
            char c='A';
            for(int j=1;j<=i;j++){
                System.out.print(c++);
            }
            System.out.println();
        }
    }

    static void pat14(int n){
        for(int i=1;i<=n;i++){
           for(char c='A';c<='A'+n-i;c++){
            System.out.print(c);
           }
            System.out.println();
        }
    }
    static void pat15(int n){
        for(int i=1;i<=n;i++){
           for(char c='A';c<='A'+i-1;c++){
            System.out.print(c);
           }
            System.out.println();
        }
    }
    static void pat16(int n){
        for(int i=1;i<=n;i++){
            char c=(char)('A'+i-1);
           for(int j=1;j<=i;j++){
            System.out.print(c);
           }
            System.out.println();
        }
    }

    static void pat17(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            char ch='A';
            int breakpoint= (2*i)/2;
            for(int j=1;j<=2*i-1;j++){
                System.out.print(ch);
                if(j<breakpoint) ch++;
                else ch--;
            }
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            System.out.println();   
        }
    }
    static void pat18(int n){
        for(int i=1;i<=n;i++){
            for(char c= (char) ('E'-i+1);c<='E';c++){
                System.out.print(c);
            }
            System.out.println();
        }
    }

    static void pat19(int n){
        // int space
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(i-1);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            System.out.println();

            }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
            }
        }
    static void pat20(int n){
        int space=2*n-2;
        for(int i=1;i<=2*n-1;i++){
            int star=i;
            if(i>n) star=2*n-i;
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            if(i<n) space-=2;
            else space+=2;
            System.out.println();
        }
    }

    static void pat21(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==1 || j==1 || j==n ||i==n)
                System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

    static void pat22(int n){
        for(int i=0; i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                int top=i;
                int left=j;
                int right=(2*n-2)-j;
                int bottom=(2*n-2)-i;
                int min=Math.min(Math.min(top,bottom),Math.min(left,right));
                System.out.print((n-min)+" ");
            }
            System.out.println();
        }
    }
}
