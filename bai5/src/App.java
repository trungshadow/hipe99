import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("nhap vao so nguyen: ");
        int a = scan.nextInt();
        String result = a%2==0 ? "so chan":"so le";
        System.out.println(result);
    }
}
