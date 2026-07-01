package model;

public class DienMay extends HangHoa {

    private static final double VAT_RATE = 0.10;

    private int thoiGianBaoHanh;
    private double congSuat;

    public DienMay(String maHang,
                   String tenHang,
                   int soLuongTon,
                   double donGia,
                   int thoiGianBaoHanh,
                   double congSuat) {

        super(maHang, tenHang, soLuongTon, donGia);
        setThoiGianBaoHanh(thoiGianBaoHanh);
        setCongSuat(congSuat);
    }

    public int getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(int thoiGianBaoHanh) {
        if (thoiGianBaoHanh <= 0) {
            throw new IllegalArgumentException("Thời gian bảo hành phải > 0.");
        }

        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public double getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(double congSuat) {
        if (congSuat <= 0) {
            throw new IllegalArgumentException("Công suất phải > 0.");
        }

        this.congSuat = congSuat;
    }

    @Override
    public double tinhVAT() {
        return thanhTien() * VAT_RATE;
    }

    @Override
    public String danhGia() {
        if (getSoLuongTon() < 3) {
            return "Bán được";
        }

        return "Không đánh giá";
    }

    @Override
    public String toString() {
        return dinhDangDong(
                "Điện máy",
                "",
                "",
                "",
                String.valueOf(thoiGianBaoHanh),
                String.format("%.2f", congSuat),
                "",
                ""
        );
    }
}
