
import java.util.Arrays;

public class Productexcepitself {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};
        int n = arr.length;

        int[] result = new int[n];

        // Step 1: Calculate prefix product
        int prefix = 1;

        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix = prefix * arr[i];
        }

        // Step 2: Calculate suffix product
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * arr[i];
        }

        // Step 3: Print result
        System.out.println(Arrays.toString(result));
    }
}
