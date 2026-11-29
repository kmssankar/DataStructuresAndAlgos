package greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GasStation {

    public static void main(String[] args) {

        int[] gas = new int[]{1, 2, 3, 4, 5};
        int[] cost = new int[]{3, 4, 5, 1, 2};

        System.out.println( canCompleteCircuit(gas, cost));
    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {

        int start = 0, remaining = 0;
        Integer[] remGas = new Integer[gas.length * 2];
        int maxIdx = -1;
        int maxRemaining = Integer.MIN_VALUE;
        //
        for(int i = 0; i < gas.length; i++) {
           remGas[i] = gas[i] - cost[i];
           if(remGas[i] >  maxRemaining) {
               maxIdx = i;
               maxRemaining = remGas[i];
           }
        }
        List<Integer> list = new ArrayList<>();

        list.addAll(Arrays.asList(remGas));
        list.addAll(gas.length, Arrays.asList(remGas));

        System.out.println(list);

       int processed = 0;
        int processIndex = maxIdx;
        int runSum = 0;

        while(processed < remGas.length) {
           runSum += list.get(processIndex);
           if(runSum < 0){
               return -1;
           }
           processed ++;
           processIndex ++;
        }

        return maxIdx;
    }
}
