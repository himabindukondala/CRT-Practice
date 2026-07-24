public class underflow {
    public static void main(String[] args) {
        byte b = -128;
        b--;
        System.out.println(b);
    }
}