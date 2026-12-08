import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // khối lệnh switch case
        // switch (giatri)
        // {
        //     case giaitri1:
        //         code
        //         break;
        //     case giaitri2:
        //         code
        //         break;
        //     ...
        //     default:
        //         code 
        //         break;
        // }
        //int a=2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so thu nhat: ");
        int a = sc.nextInt();
        switch (a) {
            case 1:
                System.out.println("Mot");
                break;
            case 2:
                System.out.println("Hai");
                break;
            case 3:
                System.out.println("Ba");
                break;
        
            default:
                System.out.println("So nay khong nam trong khoang tu 1 den 3");
                break;
        }
    }
}
