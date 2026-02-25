import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        int choice;
        int[] a;
        Scanner sc = new Scanner(System.in);
        do {
            Menu();
            System.out.print("Nhập lựa chọn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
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
                    if (isPalindrome(a))
                        System.out.println("Mảng đối xứng.");
                    else
                        System.out.println("Mảng không đối xứng.");
                    break;
                case 2:
                    System.out.print("Nhập số phần tử của mảng: ");
                    n = sc.nextInt();
                    if (n <= 0) {
                        System.out.println("Số luong phần tử phải lớn hơn 0. Vui lòng nhập lại!");
                        continue;
                    }
                    a = new int[n];
                    System.out.print("Nhập các phần tử của mảng: ");
                    for (int i = 0; i < n; i++) {
                        a[i] = sc.nextInt();
                    }
                    findNumber(a);
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Không hợp lệ. Vui lòng nhập lại!");
            }
        } while (choice != 0);
    }

    public static boolean isPalindrome(int[] a) {
        int n = a.length;
        for (int i = 0; i < n / 2; i++) {
            if (a[i] != a[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }

    public static void findNumber(int[] a) {
        int n = a.length, maxCount = 0, num = a[0];
        for (int i = 0; i < n; ++i) {
            int count = 0;
            for (int j = 0; j < n; ++j) {
                if (a[i] == a[j])
                    count++;
            }
            if (count > maxCount) {
                maxCount = count;
                num = a[i];
            }
        }
        System.out.println("Số xuất hiện nhiều nhất: " + num);
        System.out.println("Số lần xuất hiện: " + maxCount);
    }

    public static void Menu() {
        System.out.println("\n====================");
        System.out.println("1. Check if array is palindrome");
        System.out.println("2. Find number appears most ");
        System.out.println("0. Exit");
    }

}