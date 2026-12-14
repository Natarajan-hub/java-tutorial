
import java.util.Arrays;

 class Array3 {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};

        byte[] replica = {10, 20, 50, 40};

        int result = firstDiffIndex(primary, replica);

        if (result == -1) {
            System.out.println("Both arrays are identical");
        } else {
            System.out.println("First difference at index: " + result);
        }
    }
}
