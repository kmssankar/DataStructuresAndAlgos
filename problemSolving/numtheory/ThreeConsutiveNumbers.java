package numtheory;

public class ThreeConsutiveNumbers {

    public static void main(String[] args) {

    }

    public long[] sumOfThree(long num) {

        int mid = (int) num / 3 ;

        if(mid < 2){
            return new long[]{};
        }

        int mid_minus_1 = mid - 1 ;
        int mid_plus_1 = mid + 1 ;

        return new long[]{mid_minus_1, mid, mid_plus_1};


    }
}
