import service.QuanLyKho;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyKho kho = taoKho(sc);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm hàng hóa");
            System.out.println("2. In danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1:
                        kho.themHang();
                        break;
                    case 2:
                        kho.xuatDanhSach();
                        break;
                    case 0:
                        System.out.println("Thoát chương trình!");
                        return;
                    default:
                        System.out.println("Chọn sai!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số.");
            }
        }
    }

    private static QuanLyKho taoKho(Scanner sc) {
        while (true) {
            try {
                System.out.print("Nhập số lượng hàng tối đa: ");
                int size = Integer.parseInt(sc.nextLine());
                return new QuanLyKho(size);
            } catch (NumberFormatException e) {
                System.out.println("Số lượng hàng tối đa phải là số nguyên.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
