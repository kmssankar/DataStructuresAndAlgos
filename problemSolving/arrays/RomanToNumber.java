package arrays;

public class RomanToNumber {

    public static void main(String[] args) {

        System.out.println(romanToInt("LVIII"));
    }
    /*
    Example 1:
-------
XXIX - 29
-------
Input: s = "III"
Output: 3
Explanation: III = 3.
Example 2:

Input: s = "LVIII"
Output: 58
Explanation: L = 50, V= 5, III = 3.
Example 3:

Input: s = "MCMXCIV"
Output: 1994
Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.

     */

    public static int romanToInt(String s) {

        int num = 0;

        int len = s.length();

        boolean fiveSet = false;
        boolean tensSet = false;
        boolean fiftySet = false;

        boolean hundredsSet =false;
        boolean fiveHundredsSet =false;
        boolean thousandsSet =false;

        char[] inputArray = s.toCharArray();
        int sum = 0;

        for(int i = len-1; i >= 0; i--) {

            if(inputArray[i]=='I'){
             if(fiveSet|| tensSet) {
                 sum += (-1);
             }
             else{
                 sum += 1;
             }

             }
             else if( inputArray[i]=='V'){
                 fiveSet = true;
                 sum += 5;
             }

            if(inputArray[i]=='X'){
                tensSet = true;
                if(fiftySet|| hundredsSet) {
                    sum += (-1)* 10;
                }
                else{
                    sum += 10;
                }

            }
            else if( inputArray[i]=='L'){
                fiftySet = true;
                sum += 50;
            }

            if(inputArray[i]=='C'){
                hundredsSet = true;
                if(fiftySet|| thousandsSet) {
                    sum += (-1)* 100;
                }
                else{
                    sum += 100;
                }

            }
            else if( inputArray[i]=='D'){
                fiveHundredsSet = true;
                sum += 500;
            }

            if(inputArray[i]=='M'){
                thousandsSet = true;
                sum +=1000;
            }

            }

        return sum;
    }
}
