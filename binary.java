class Binary{
 static String  add(String a, String b){
    int i = a.length() - 1;
    int j = b.length() - 1;
    int c = 0;
    int b1, b2,sum;
    String result = "";
    while(i >= 0 || j >= 0 || c == 1){
        b1 = (i >= 0) ? a.charAt(i) - '0' : 0;
        b2 = (j >= 0) ? b.charAt(j) - '0' : 0;
        sum = b1 + b2+ c ;
        c=sum%2;
        sum=sum/2;
        result = c + result;
        i--;
       j--;
}
return result;
}
public static void main(String args[]){

    String a = "1101";
    String b = "1011";
    System.out.println(add(a, b));
}
}