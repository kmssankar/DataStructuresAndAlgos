package javastreamprobs;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem01 {

    public static void main(String[] args) {

        List<String> inputString = new ArrayList<String>();
        inputString.add("a");
        inputString.add("b");
        inputString.add("c");
        inputString.add("a");
        inputString.add("c");

        Map<String,List<String>> output = inputString.stream().collect(Collectors.groupingBy(e -> e));

        output.forEach((k,v)->{
            System.out.println(k);

        });
    }


}
