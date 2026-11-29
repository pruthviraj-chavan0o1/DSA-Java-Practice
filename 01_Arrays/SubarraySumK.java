
import java.util.HashMap;

public class SubarraySumK {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

            int remaining = sum - k;

            if (map.containsKey(remaining)) {
                count = count + map.get(remaining);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Total Subarrays: " + count);
    }
}
