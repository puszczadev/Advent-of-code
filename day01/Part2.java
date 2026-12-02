package day01;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

public class Part2 {
    public static void main(String[] args) throws FileNotFoundException {
        File database = new File("day01/input.txt");
        Map<Integer, Integer> map = new HashMap<>();
        Scanner reader = new Scanner(database);

        // count occurrences of each id
        while (reader.hasNextInt()) {
            int id = reader.nextInt();
            if (map.containsKey(id)) {
                int count = map.get(id);
                map.put(id, count + 1);
            } else {
                map.put(id, 1);
            }
        }

        reader.close();
        long answer = 1;

        // multiply 3 least frequent ids 
        for (int i = 0; i < 3; i++) {
            int leastId = Collections.min(map.entrySet(), Map.Entry.comparingByValue()).getKey();
            System.out.println(leastId);
            answer *= leastId;
            map.remove(leastId);
        }
        System.out.println(answer);
    }
}
