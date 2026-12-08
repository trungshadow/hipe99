import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("nhap vao so nguyen: ");
        int a = scan.nextInt();
        if (a%2==0) {
            System.out.println(a + " la so chan");
        }
        else
            System.out.println(a + " la so le");
    }
}