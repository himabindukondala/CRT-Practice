import java.util.*;
public class MergeString {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter 2 strings:");
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < s1.length() && i < s2.length()) {
            result.append(s1.charAt(i));
            result.append(s2.charAt(i));
            i++;
        }
        while (i < s1.length()) {
            result.append(s1.charAt(i));
            i++;
        }
        while (i < s2.length()) {
            result.append(s2.charAt(i));
            i++;
        }
        System.out.println(result);
    }
}
