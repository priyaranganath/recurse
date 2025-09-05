public class FriendsPairing {

    public static int frndsPair(int n){
        //base case
        if(n==1||n==2){
            return n;
        }
        //choices
        //single person
     //   int f1=frndsPair(n-1);

        //2 frnds pair
    //    int f2=(n-1)*frndsPair(n-2);

        //total ways
     //   int totalWays=f1+f2;
     //   return totalWays;

        return frndsPair(n-1)+(n-1)*frndsPair(n-2);
    }

    public static void main(String[] args) {
        System.out.println(frndsPair(3));
    }
}
