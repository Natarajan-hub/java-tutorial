class Decimal2{
    public String convert(int n){
        String b ="";
        int r;
        while(n>0){
            r=n%2;
            b=b+r;
            n=n/2;
        }
        return b;
    }
    public static void main(String args[]){
        Decimal2 d=new Decimal2();
        System.out.println(d.convert(10));
    }
}