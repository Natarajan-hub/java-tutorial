class Hexadecimal{
    public String convert(int n){
        String h="";
        int r;
        char c[] ={'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        while(n>0){
            r=n%16;
            h=c[r]+h;
            n=n/16;
        }
        return h;
    }
    public static void main(String args[]){
        Hexadecimal h=new Hexadecimal();
        System.out.println(h.convert(10));
    }
}