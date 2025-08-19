import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        final int COUNT = 5; // hằng số xác định số lượng số cần nhập
        int sum = 0; // biến tích lũy
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập " + COUNT + " số nguyên:");

        for (int i = 1; i <= COUNT; i++) {
            System.out.print("Nhập số thứ " + i + ": ");
            int number = sc.nextInt();
            sum += number; // cộng dồn vào biến tích lũy
        }

        double average = (double) sum / COUNT; // ép kiểu để tránh chia nguyên
        System.out.println("Giá trị trung bình là: " + average);

        sc.close();
    }
}
