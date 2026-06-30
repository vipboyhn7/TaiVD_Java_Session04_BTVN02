import java.util.Scanner;

public class SumEvenOdd2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số hàng của mảng: ");
        int row = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập số cột của mảng: ");
        int col = Integer.parseInt(sc.nextLine());
        int[][] arr = new int[row][col];
        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("Phần tử [%d][%d]: ", i, j);
                arr[i][j] = Integer.parseInt(sc.nextLine());
            }
        }

        int sumEven = 0;
        int sumOdd = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] % 2 == 0) {
                    sumEven += arr[i][j];
                } else {
                    sumOdd += arr[i][j];
                }
            }
        }

        System.out.println("Tổng các số chẵn: " + sumEven);
        System.out.println("Tổng các số lẻ: " + sumOdd);
        sc.close();
    }
}
