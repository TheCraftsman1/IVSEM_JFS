class Stringconcat{
    public static void main(String [] args){
        int a = 0x21;
        int b = 021;

        System.out.println(Integer.toBinaryString(a)+" \n"+Integer.toBinaryString(b));
        System.out.println(Integer.toOctalString(a)+" \n"+Integer.toOctalString(b));
        System.out.println(Integer.toHexString(a)+" \n"+Integer.toHexString(b));
        System.out.println(a+b);
        System.out.println(a);
        System.out.println(b);

    }
}   