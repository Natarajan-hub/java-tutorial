import java.util.Scanner;
class Array2{
    public static void main(String[] args){
        int a[] =new int[10];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("The array elements are:");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }    

}