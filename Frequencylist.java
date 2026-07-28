import java.util.*;

public class Frequencylist {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 2, 3, 1, 4, 2);

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : list) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println(map);
    }
}