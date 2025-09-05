public class Tiling {

    // it gives the number of ways of arranging the 2 x 1 tiles in 2 x n floor
    public static int tiles(int n){// 2 x n

        // base case
        if(n==0 || n==1){
            return 1;
        }
        // vertical arrangement
        int ver=tiles(n-1);

        // horizontal arrangement
        int hor=tiles(n-2);

        // total number of ways
        int totWays=ver+hor;

        return totWays;

    }
    public static void main(String[] args) {
        System.out.println(tiles(4));
    }
}
