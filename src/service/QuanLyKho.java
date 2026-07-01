package service;

import model.DienMay;
import model.HangHoa;
import model.SanhSu;
import model.ThucPham;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class QuanLyKho {

    private final HangHoa[] ds;
    private int count;
    private final Scanner sc = new Scanner(System.in);

    public QuanLyKho(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Sức chứa kho phải > 0.");
        }

        ds = new HangHoa[size];
    }

    private boolean trungMa(String ma) {
        for (int i = 0; i < count; i++) {
            if (ds[i].getMaHang().equalsIgnoreCase(ma)) {
                return true;
            }
        }
        return false;
    }

    private boolean daDayKho() {
        return count == ds.length;
    }

    private void luuHang(HangHoa hangHoa) {
        ds[count++] = hangHoa;
        System.out.println("Thêm hàng hóa thành công.");
    }

    public void themHang() {
        if (daDayKho()) {
            System.out.println("Kho đã đầy, không thể thêm hàng hóa mới.");
            return;
        }

        try {
            System.out.println("Chọn loại hàng:");
            System.out.println("1. Thực phẩm");
            System.out.println("2. Điện máy");
            System.out.println("3. Sành sứ");
            System.out.print("Chọn: ");

            int chon = Integer.parseInt(sc.nextLine());
            if (chon < 1 || chon > 3) {
                System.out.println("Lựa chọn không hợp lệ.");
                return;
            }

            System.out.print("Mã hàng: ");
            String ma = sc.nextLine();

            if (trungMa(ma)) {
                System.out.println("Mã hàng đã tồn tại.");
                return;
            }

            System.out.print("Tên hàng: ");
            String ten = sc.nextLine();

            System.out.print("Số lượng tồn: ");
            int sl = Integer.parseInt(sc.nextLine());

            System.out.print("Đơn giá: ");
            double dg = Double.parseDouble(sc.nextLine());

            switch (chon) {
                case 1:
                    themThucPham(ma, ten, sl, dg);
                    break;
                case 2:
                    themDienMay(ma, ten, sl, dg);
                    break;
                case 3:
                    themSanhSu(ma, ten, sl, dg);
                    break;
                default:
                    throw new IllegalStateException("Loại hàng không hợp lệ.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu số không hợp lệ.");
        } catch (DateTimeParseException e) {
            System.out.println("Ngày phải đúng định dạng yyyy-mm-dd.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void themThucPham(String ma, String ten, int sl, double dg) {
        System.out.print("NSX (yyyy-mm-dd): ");
        LocalDate nsx = LocalDate.parse(sc.nextLine());

        System.out.print("HSD (yyyy-mm-dd): ");
        LocalDate hsd = LocalDate.parse(sc.nextLine());

        System.out.print("Nhà cung cấp: ");
        String ncc = sc.nextLine();

        luuHang(new ThucPham(ma, ten, sl, dg, nsx, hsd, ncc));
    }

    private void themDienMay(String ma, String ten, int sl, double dg) {
        System.out.print("Bảo hành (tháng): ");
        int bh = Integer.parseInt(sc.nextLine());

        System.out.print("Công suất: ");
        double cs = Double.parseDouble(sc.nextLine());

        luuHang(new DienMay(ma, ten, sl, dg, bh, cs));
    }

    private void themSanhSu(String ma, String ten, int sl, double dg) {
        System.out.print("Nhà sản xuất: ");
        String nsx = sc.nextLine();

        System.out.print("Ngày nhập kho (yyyy-mm-dd): ");
        LocalDate nk = LocalDate.parse(sc.nextLine());

        luuHang(new SanhSu(ma, ten, sl, dg, nsx, nk));
    }

    public void xuatDanhSach() {
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf((HangHoa.ROW_FORMAT) + "%n",
                "Ma",
                "Ten",
                "Loai",
                "SL",
                "Don Gia",
                "VAT",
                "Danh Gia",
                "NSX",
                "HSD",
                "Nha Cung Cap",
                "BH",
                "Cong Suat",
                "Nha San Xuat",
                "Ngay Nhap");

        for (int i = 0; i < count; i++) {
            System.out.println(ds[i]);
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
}
