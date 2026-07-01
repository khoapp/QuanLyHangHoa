package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SanhSu extends HangHoa {

    private static final double VAT_RATE = 0.10;

    private String nhaSanXuat;
    private LocalDate ngayNhapKho;

    public SanhSu(String maHang,
                  String tenHang,
                  int soLuongTon,
                  double donGia,
                  String nhaSanXuat,
                  LocalDate ngayNhapKho) {

        super(maHang, tenHang, soLuongTon, donGia);
        setNhaSanXuat(nhaSanXuat);
        setNgayNhapKho(ngayNhapKho);
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {
        if (nhaSanXuat == null || nhaSanXuat.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà sản xuất không được rỗng.");
        }

        this.nhaSanXuat = nhaSanXuat.trim();
    }

    public LocalDate getNgayNhapKho() {
        return ngayNhapKho;
    }

    public void setNgayNhapKho(LocalDate ngayNhapKho) {
        if (ngayNhapKho == null) {
            throw new IllegalArgumentException("Ngày nhập kho không được null.");
        }

        this.ngayNhapKho = ngayNhapKho;
    }

    @Override
    public double tinhVAT() {
        return thanhTien() * VAT_RATE;
    }

    @Override
    public String danhGia() {
        long soNgayLuuKho = ChronoUnit.DAYS.between(ngayNhapKho, LocalDate.now());

        if (getSoLuongTon() > 50 && soNgayLuuKho > 10) {
            return "Bán chậm";
        }

        return "Không đánh giá";
    }

    @Override
    public String toString() {
        return dinhDangDong(
                "Sành sứ",
                "",
                "",
                "",
                "",
                "",
                nhaSanXuat,
                ngayNhapKho.toString()
        );
    }
}
