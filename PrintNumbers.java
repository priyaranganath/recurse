/*public class PrintNumbers {
    public static void printNumbers(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        System.out.print(n+" ");
        printNumbers(n-1);
    }
    public static void main(String args[]){
        int n=10;
        printNumbers(n);
    }
}

 */



// factorial of a number

public class PrintNumbers{
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        int fnm1=fact(n-1);
        int fn=n*fact(n-1);
        return fn;
    }


    public static int calcSum(int n){
        if (n==1){
            return 1;
        }
        //int fnm1=calcSum(n-1);
        int fn=n+calcSum(n-1);
        return fn;
    }

// fibonacci
    public static int fibonacci(int n){
        if(n==0||n==1){
            return n;
        }
        int fn=fibonacci(n-1)+fibonacci(n-2);
        return fn;
    }

    // check if the array is sorted or no
    public static boolean isSorted(int arr[],int i){
        if(i== arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr,i+1);
    }
    public static void main(String[] args) {
        int n=5;
        int arr[]={1,2,5,3,4};
      //  System.out.println(fact(n));
      //  System.out.println(calcSum(n));
       // System.out.println(fibonacci(10));
        System.out.println(isSorted(arr,0));
        System.out.println(arr.length);
    }
}