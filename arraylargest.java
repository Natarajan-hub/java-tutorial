import java.util.Scanner;
class Arraylargest{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int largest=0;
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("the largest of array:");
        for(int i=0;i<5;i++){
            if(a[i]>largest){
                largest=a[i];
            }
        }
        System.out.println(largest);
    }
}

        