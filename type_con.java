public class type_con {
    public static void main(String[] args) {
        int i = 100;
        double d = i;
        double x = 45.67;
        int y = (int) x;
        char ch = 'A';
        int ascii = ch;
        int num = 66;
        char c = (char) num;
        System.out.println("Int to Double : " + d);
        System.out.println("Double to Int : " + y);
        System.out.println("Char to ASCII : " + ascii);
        System.out.println("ASCII to Char : " + c);
    }
}