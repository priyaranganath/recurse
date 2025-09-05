public class Practice {
    /*
    public static void printIndex(int arr[],int key,int idx){
        if(idx== arr.length){
            return;
        }
        if(arr[idx]==key){
            System.out.print(idx + " ");
        }
        printIndex(arr,key,idx+1);
    }

    public static void main(String[] args) {
        int arr[]={3,2,4,5,6,2,7,2,2};
        int key=2;
        printIndex(arr,2,0);
    }

     */

/*
    // convert the numbers into string (ex: 1234 -> one two three four)

    public static void string(int n){
        String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        //base case
        if(n==0){
            return;
        }
        int lastDigit=n%10;
        string(n/10);
        System.out.print(digits[lastDigit] + " ");

    }

    public static void main(String args[]){
       string(1947);
    }

 */



    // length of a string using recusion


    public static int lenght(String str){
        //base case
        if(str==""){
            return 0;
        }
        return lenght(str.substring(1))+1;
    }
    public static void main(String args[]){
        String str="priya";
        System.out.println(lenght(str));
    }
}
