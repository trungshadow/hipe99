import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        try{
            int a=0;
            Scanner scan = new Scanner(System.in);
            System.out.println("nhap vao so nguyen: ");
            a = scan.nextInt();
            System.out.println("so vua nhap: "+a);
        }
        catch(Exception e)
        {
                System.out.println("ban phai nhap so");
        }
    }
}