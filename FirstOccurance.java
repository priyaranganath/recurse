public class FirstOccurance {
    public static int firstOccur(int arr[],int key,int i){
        if(i== arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return firstOccur(arr,key,i+1);
    }




    // x pow n , finding the value using recursion

    public static int xpn(int x,int n){
        if(n==0){
            return 1;
        }
        return x*xpn(x,n-1);
    }


    // x power n , optimised solution TC = O(logn)

    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        int halfpow=power(x,n/2);
        int halfpowSq=halfpow*halfpow;
        if(n%2!=0){
            halfpowSq=x*halfpowSq;
        }
        return halfpowSq;
    }
    public static void main(String[] args) {
        int arr[]={2,3,5,6,1,8,5,7,3,9};
        //System.out.println(firstOccur(arr,5,0));
       // System.out.println(lastOccur(arr,5, arr.length-1));
        //System.out.println(xpn(2,10));
        System.out.println(power(2,5));
    }
}
