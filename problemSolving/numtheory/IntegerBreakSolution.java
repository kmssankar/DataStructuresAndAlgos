package numtheory;

public class IntegerBreakSolution {
    public static void main(String[] args) {

    }

    public int integerBreak(int n) {

        if (n == 2) return 1;
        if (n == 3) return 2;
        if (n == 4) return 4;
        int threes = n / 3;
        int rem =  n % 3;

        int prod = 1;
        for (int i = 1; i <= threes; i++) {
            prod *= 3;
        }
        if (rem == 1){
            prod = (prod / 3) * (4);
        }
        return rem > 1 ? prod * rem : prod;
    }
}
