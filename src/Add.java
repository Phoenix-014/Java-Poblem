import java.util.*;
public class Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = sc.nextInt();
        System.out.println("Enter a number");
        int b = sc.nextInt();
        int add = a+b;
        System.out.println("The addition result is: " + add);
        sc.close();
    }
}
