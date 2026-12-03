import java.util.Scanner;
class Arraysum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int sum=0;
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("the sum of array:");
        for(int i=0;i<5;i++){
            sum=sum+a[i];
        }
        System.out.println(sum);

    }
}