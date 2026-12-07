import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day2_1 {

    private static final String WAYPOINTS = "roygbv";

    static void main() throws IOException {
        BufferedReader programInput = new BufferedReader(new FileReader("input/day2.txt"));
        List<Character> list = new ArrayList<>();
        String str;
        while ((str = programInput.readLine()) != null) {
            for (int i = 0; i < str.length(); i++) {
                list.add(str.charAt(i));
            }
        }
        int distance = 0;
        int position = 0;
        for (Character entry : list) {
            do {
                position = (position + 1) % WAYPOINTS.length();
                distance++;
            } while (WAYPOINTS.charAt(position) != entry);
        }
        System.out.println(distance);
    }


}
