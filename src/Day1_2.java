import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1_2 {


    static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("input/day1.txt"));
        List<Integer> output = new ArrayList<>();
        Map<String, Integer> input2 = new HashMap<>();
        int product = 1;

        for (var entry : input) {
            input2.put(entry, 0);
        }
        for (String entry : input) {
            for (String entry2 : input2.keySet()) {
                if (entry.equals(entry2)) {
                    input2.put(entry, input2.get(entry) + 1);
                }
            }
        }
        for (int i = 0; i < 3; i++) {
            int min = Integer.MAX_VALUE;
            String key = "1";
            for (Map.Entry<String, Integer> entry : input2.entrySet()) {
                if (min > entry.getValue()) {
                    min = entry.getValue();
                    key = entry.getKey();
                }
            }
            output.add(Integer.parseInt(key));
            input2.remove(key);
        }
        for (Integer entry : output) {
            product *= entry;
        }
        System.out.println(product);
    }
}


