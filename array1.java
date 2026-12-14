
import java.util.Arrays;
class Array1 {

    public static double[] extractWindow(double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }

        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5};

        int start = 1;
        int end = 5;

        double[] result = extractWindow(samples, start, end);

        System.out.println("Extracted Window:");

        System.out.println(Arrays.toString(result));
    }
}
