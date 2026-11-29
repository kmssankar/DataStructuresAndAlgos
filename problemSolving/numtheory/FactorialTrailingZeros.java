package numtheory;

public class FactorialTrailingZeros {

    public static void main(String[] args) {

    }

    public int trailingZeroes(int n) {

        int tens = n / 10;
        int fives = (n / 5) ;
        int fivesrem = fives;
        while(fivesrem > 4 ) {
            int noOfFives= fivesrem / 5;
            fives = fives + noOfFives;
            fivesrem = noOfFives;
        }
        fives = fives - tens;
        return fives + tens;

    }
}
