import java.util.Scanner;

public class Main {

    // Hàm sắp xếp chọn giảm dần
    public static void selectionSortDesc(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // Hoán đổi
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }

    // Tìm kiếm tuyến tính
    public static int linearSearch(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // Tìm kiếm nhị phân (cho mảng giảm dần)
    public static int binarySearchDesc(int[] arr, int x) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == x) {
                return mid;
            }

            if (arr[mid] < x) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Nhập kích thước mảng
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Nhập giá trị mảng
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Sắp xếp mảng giảm dần
        selectionSortDesc(arr);

        // Hiển thị mảng sau khi sắp xếp
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // Nhập số cần tìm
        System.out.print("\nNhập số cần tìm: ");
        int x = sc.nextInt();

        // Tìm kiếm tuyến tính
        int linearResult = linearSearch(arr, x);

        // Tìm kiếm nhị phân
        int binaryResult = binarySearchDesc(arr, x);

        // Hiển thị kết quả
        if (linearResult != -1) {
            System.out.println("Tìm kiếm tuyến tính: Tìm thấy tại vị trí " + linearResult);
        } else {
            System.out.println("Tìm kiếm tuyến tính: Không tìm thấy.");
        }

        if (binaryResult != -1) {
            System.out.println("Tìm kiếm nhị phân: Tìm thấy tại vị trí " + binaryResult);
        } else {
            System.out.println("Tìm kiếm nhị phân: Không tìm thấy.");
        }

        sc.close();
    }
}