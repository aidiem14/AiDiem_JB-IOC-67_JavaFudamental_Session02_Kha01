package Kha01;
import java.util.Scanner;

public class TongTu1DenN {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập số nguyên dương N
        System.out.print("Nhập số nguyên dương: ");
        int n = sc.nextInt();

        //Kiểm tra điều kiênj
        if (n <= 0) {
            System.out.print("Số bạn nhập không hợp lệ!");
            return;
        }

        // Tính tổng các số từ 1 đến N
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        //Hiển thị kết quả
        System.out.print("Tổng các số từ 1 đến " + n + " là: " + sum);

        sc.close();
    }
}
