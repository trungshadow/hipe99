public class App {
    public static void main(String[] args) throws Exception {
        /*
        hàm là một đoạn code được viết trong 1 khối, sẽ được sử dụng nếu hàm đó được gọi
        cú pháp:
            tamvuc kieudulieu tenham(co/khong tham so){code}
        các loại hàm:
            Hàm không có giá trị trả về, khi đó kiểu dữ liệu sẽ dùng từ khóa void
            hàm có giá trị trả về: sử dụng từ khóa return
        */
       //gọi hàm hello
       hello();
       int result = cong(3,5);
        System.out.println("ket qua phep cong: " + result);
       //hàm không có giá trị trả về
       public static void hello(){
        System.out.println("hello world");
       }
       //hàm  có giá trị trả về
       public static int cong{int a, int b){
            int tong = a+ b;
            return tong;
       }
    
    }
}