package model;

public abstract class HangHoa {

    public static final String ROW_FORMAT =
            "%-10s %-20s %-12s %-8s %-12s %-12s %-16s %-12s %-12s %-18s %-10s %-14s %-18s %-12s";

    private final String maHang;
    private String tenHang;
    private int soLuongTon;
    private double donGia;

    protected HangHoa(String maHang, String tenHang, int soLuongTon, double donGia) {
        if (maHang == null || maHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hàng không được rỗng.");
        }

        this.maHang = maHang.trim();
        setTenHang(tenHang);
        setSoLuongTon(soLuongTon);
        setDonGia(donGia);
    }

    public String getMaHang() {
        return maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        if (tenHang == null || tenHang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên hàng không được rỗng.");
        }

        this.tenHang = tenHang.trim();
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        if (soLuongTon < 0) {
            throw new IllegalArgumentException("Số lượng tồn phải >= 0.");
        }

        this.soLuongTon = soLuongTon;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá phải > 0.");
        }

        this.donGia = donGia;
    }

    public abstract double tinhVAT();

    public abstract String danhGia();

    public double thanhTien() {
        return donGia * soLuongTon;
    }

    protected String dinhDangDong(String loaiHang,
                                  String ngaySanXuat,
                                  String ngayHetHan,
                                  String nhaCungCap,
                                  String thoiGianBaoHanh,
                                  String congSuat,
                                  String nhaSanXuat,
                                  String ngayNhapKho) {
        return String.format(
                ROW_FORMAT,
                maHang,
                tenHang,
                loaiHang,
                String.valueOf(soLuongTon),
                String.format("%.2f", donGia),
                String.format("%.2f", tinhVAT()),
                danhGia(),
                ngaySanXuat,
                ngayHetHan,
                nhaCungCap,
                thoiGianBaoHanh,
                congSuat,
                nhaSanXuat,
                ngayNhapKho
        );
    }
}
