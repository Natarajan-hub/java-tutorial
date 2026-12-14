
import java.util.Arrays;

class Array6 {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Arun", 85, 45000.5},
            {"Bala", 90, new Object[]{10, 20}}
        };

        Object[][] sheet2 = {
            {"Arun", 85, 45000.5},
            {"Bala", 90, new Object[]{10, 20}}
        };

        boolean equal = areSheetsEqual(sheet1, sheet2);

        System.out.println("Are sheets equal? " + equal);

        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);

        System.out.println("Sheet 1 Digest: " + digest1);
        System.out.println("Sheet 2 Digest: " + digest2);

        System.out.println("Are digests equal? " + (digest1 == digest2));
    }
}
