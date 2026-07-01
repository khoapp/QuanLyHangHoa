package model;

import java.time.LocalDate;

public class ThucPham extends HangHoa {

    private static final double VAT_RATE = 0.05;

    private LocalDate ngaySanXuat;
    private LocalDate ngayHetHan;
    private String nhaCungCap;

    public ThucPham(String maHang,
                    String tenHang,
                    int soLuongTon,
                    double donGia,
                    LocalDate ngaySanXuat,
                    LocalDate ngayHetHan,
                    String nhaCungCap) {

        super(maHang, tenHang, soLuongTon, donGia);
        setNgaySanXuat(ngaySanXuat);
        setNgayHetHan(ngayHetHan);
        setNhaCungCap(nhaCungCap);
    }

    public LocalDate getNgaySanXuat() {
        return ngaySanXuat;
    }

    public void setNgaySanXuat(LocalDate ngaySanXuat) {
        if (ngaySanXuat == null) {
            throw new IllegalArgumentException("Ngày sản xuất không được null.");
        }
        if (ngayHetHan != null && ngayHetHan.isBefore(ngaySanXuat)) {
            throw new IllegalArgumentException("Ngày hết hạn phải >= ngày sản xuất.");
        }

        this.ngaySanXuat = ngaySanXuat;
    }

    public LocalDate getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(LocalDate ngayHetHan) {
        if (ngayHetHan == null) {
            throw new IllegalArgumentException("Ngày hết hạn không được null.");
        }
        if (ngaySanXuat != null && ngayHetHan.isBefore(ngaySanXuat)) {
            throw new IllegalArgumentException("Ngày hết hạn phải >= ngày sản xuất.");
        }

        this.ngayHetHan = ngayHetHan;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        if (nhaCungCap == null || nhaCungCap.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà cung cấp không được rỗng.");
        }

        this.nhaCungCap = nhaCungCap.trim();
    }

    @Override
    public double tinhVAT() {
        return thanhTien() * VAT_RATE;
    }

    @Override
    public String danhGia() {
        if (getSoLuongTon() > 0 && LocalDate.now().isAfter(ngayHetHan)) {
            return "Khó bán";
        }

        return "Không đánh giá";
    }

    @Override
    public String toString() {
        return dinhDangDong(
                "Thực phẩm",
                ngaySanXuat.toString(),
                ngayHetHan.toString(),
                nhaCungCap,
                "",
                "",
                "",
                ""
        );
    }
}
