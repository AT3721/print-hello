import java.util.Scanner;

public class printHello {
    static void main(String[] args) {
        System.out.print("Input your name: ");

        Scanner sc = new Scanner(System.in);
        String name = sc.next();

        System.out.println("Hello: " + name);
    }
}
