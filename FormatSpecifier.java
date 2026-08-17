public class FormatSpecifier 
{
    public static void main(String[] args) {
        char C= 'K';
        int I=56;
        boolean B= true;
        String S= "Kazi Imtiaz Hossain";
        float F= 34.978f;
        double D=98.07;
        short Sh= 3483;

        System.out.printf("Integer: %d\n",I );
        System.out.printf("Character: %c\n",C );
        System.out.printf("Boolean: %b\n",B );
        System.out.printf("String: %s\n",S );
        System.out.printf("Float: %.3f\n",F );
        System.out.printf("Double: %.3f\n",D );
        System.out.printf("Short: %d\n",Sh );
    }
}
