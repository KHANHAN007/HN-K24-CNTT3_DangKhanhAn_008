import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a;
        while (true) {
            System.out.print("Nhập số phần tử của mảng: ");
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Số luong phần tử phải lớn hơn 0. Vui lòng nhập lại!");
                continue;
            }
            a = new int[n];
            System.out.print("Nhập các phần tử của mảng: ");
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int k;
            System.out.print("Nhập k: ");
            k = sc.nextInt();
            findSumNumber(a, k);
            return;
        }
    }

    public static void findSumNumber(int[] a, int k) {
        int n = a.length;
        for (int i = 0; i < n - 1; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (a[i] + a[j] == k) {
                    System.out.println("Cặp tìm được là " + a[i] + " và " + a[j]);
                    return;
                }
            }
        }
        System.out.println("Không tồn tại cặp nào có tổng bằng " + k);
    }
}
