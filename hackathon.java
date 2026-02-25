import java.util.Scanner;

public class hackathon {

    // câu 2 phần 1: loại bỏ phần tử trùng
    public static void removeDuplicateElements(int[] arr, int n) {
        if (n <= 0) {
            System.out.println(" Số lượng phần tử không thể nhỏ hơn 0");
            return;
        }

        boolean[] isDuplicate = new boolean[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isDuplicate[i] = true;
                    break;
                }
            }
        }

        System.out.print("Mảng sau khi loại bỏ các số trùng lặp: ");
        for (int i = 0; i < n; i++) {
            if (!isDuplicate[i]) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }

    // câu 2 phần 2: tìm đoạn tăng liên tiếp dài nhất
    public static void longestIncreasingSubarray(int[] arr, int n) {
        if (n <= 0) {
            System.out.println("Mảng không hợp lệ.");
            return;
        }

        int maxLength = 1;
        int currentLength = 1;
        int endIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            if (currentLength > maxLength) {
                maxLength = currentLength;
                endIndex = i;
            }
        }

        System.out.println("Độ dài: " + maxLength);
        System.out.print("Dãy phần tử tăng liên tiếp dài nhất: ");
        for (int i = endIndex - maxLength + 1; i <= endIndex; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // câu 3: kiểm tra anagram
    public static boolean isAnagram(String s1, String s2) {
        s1 = s1.replaceAll("\\s+", "").toLowerCase();
        s2 = s2.replaceAll("\\s+", "").toLowerCase();

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] count = new int[256];

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử: ");
        int n = sc.nextInt();

        if (n > 0 && n < 100) {
            int[] arr = new int[n];
            System.out.println("Nhập các phần tử:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            removeDuplicateElements(arr, n);

            longestIncreasingSubarray(arr, n);
        } else {
            System.out.println("Lỗi: Số lượng phần tử không thể nhỏ hơn 0");
        }

        sc.nextLine();

        System.out.print("Nhập chuỗi thứ nhất: ");
        String s1 = sc.nextLine();

        System.out.print("Nhập chuỗi thứ hai: ");
        String s2 = sc.nextLine();

        if (isAnagram(s1, s2)) {
            System.out.println("Hai chuỗi là Anagram");
        } else {
            System.out.println("Hai chuỗi không phải là Anagram");
        }

        sc.close();
    }
}