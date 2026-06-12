public class relationaloperators {
    public static void main(String[] args) {
        double b = 2.6;
        double c = 6.7;
        boolean result = b<=c;
        boolean result1 = b>=c;
        boolean result2 = b==c;
        boolean result3 = b!=c;
        boolean result4 = b<c;
        boolean result5 = b>c;
        boolean result6 = b>=c && b!=c;//logical and operator
        boolean result7 = b>=c || b!=c;//logical or operator
        System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
        System.out.println(result5);
        System.out.println(result6);
        System.out.println(result7);
    }
    
}
