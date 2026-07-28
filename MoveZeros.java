import java.util.*;

public class MoveZeros {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1, 0, 2, 0, 3, 4, 0));

        List<Integer> result = new ArrayList<>();

        
        for (int num : list) {
            if (num != 0) {
                result.add(num);
            }
        }


        while (result.size() < list.size()) {
            result.add(0);
        }

        System.out.println(result);
    }
}
