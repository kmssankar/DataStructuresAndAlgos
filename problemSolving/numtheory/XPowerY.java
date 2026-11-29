package numtheory;

public class XPowerY {

    public static void main(String[] args) {

    }

    public double myPow(double x, int n) {
        if(x == -1.00000){
            return n%2 == 0 ?  x * -1 : x;
        }
        if(x == 1.0000){
            return x;
        }
        double result = 1;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                if (result != 0) {
                    result = result * x;
                    if (result == 1 || result == -1)
                        return result;
                } else {
                    return 0;
                }
            }
        } else {
            for (int i = n; i < 0; i++) {
                if (result != 0) {
                    result = result * x;
                } else {
                    return 0;
                }
            }
            result = 1 / result;
        }
        return result;
    }
}
