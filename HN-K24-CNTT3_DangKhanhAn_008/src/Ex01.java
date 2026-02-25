import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        int choice;
        String str;
        Scanner sc = new Scanner(System.in);
        do {
            Menu();
            System.out.print("Nhập lựa chọn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Nhập chuỗi: ");
                    str = sc.nextLine();
                    CountCharacter(str);
                    break;
                case 2:
                    System.out.print("Nhập chuỗi: ");
                    str = sc.nextLine();
                    Palindrome(str);
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Không hợp lệ. Vui lòng nhập lại!");
            }
        } while (choice != 0);
    }

    public static void CountCharacter(String str) {
        int countAphabel = 0, countNum = 0, countSpecial = 0;

        if (str.length() == 0) {
            System.out.println("Lỗi không nhập nội dung.");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isLetter(c)) {
                countAphabel++;
            } else if (Character.isDigit(c)) {
                countNum++;
            } else {
                countSpecial++;
            }
        }

        System.out.println("Số chữ cái: " + countAphabel);
        System.out.println("Số chữ số: " + countNum);
        System.out.println("Số ký tự đặc biết: " + countSpecial);
    }

    public static void Palindrome(String str) {
        int n = str.length();
        if (n == 0) {
            System.out.println("Lỗi không nhập nội dung.");
            return;
        }
        for (int i = 0; i < n / 2; ++i) {
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                System.out.println("Chuỗi không phải là Palindrome.");
                return;
            }
        }
        System.out.println("Chuỗi là Palindrome.");
    }

    public static void Menu() {
        System.out.println("\n====================");
        System.out.println("1. Count Character");
        System.out.println("2. Palindrome");
        System.out.println("0. Exit");
    }

}