import java.util.Scanner;

class Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int binary1 = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int binary2 = sc.nextInt();

        int decimal1 = 0, decimal2 = 0;
        int power = 1;

        int temp = binary1;

        while (temp > 0) {
            int digit = temp % 10;
            decimal1 = decimal1 + digit * power;
            power = power * 2;
            temp = temp / 10;
        }

        power = 1;
        temp = binary2;

        while (temp > 0) {
            int digit = temp % 10;
            decimal2 = decimal2 + digit * power;
            power = power * 2;
            temp = temp / 10;
        }

        int sum = decimal1 + decimal2;

        int octal = 0;
        int place = 1;

        while (sum > 0) {
            int remainder = sum % 8;
            octal = octal + remainder * place;
            place = place * 10;
            sum = sum / 8;
        }

        System.out.println("Octal result: " + octal);
    }
}