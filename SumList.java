import java.util.*;

public class SumList {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 20, 30, 40);

        int sum = 0;

        for (int num : list) {
            sum += num;
        }

        System.out.println("Sum = " + sum);
    }
}