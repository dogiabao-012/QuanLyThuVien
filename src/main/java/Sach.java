public abstract class Sach implements IThanhtien {
    protected String tenSach;
    protected int soLuong;
    protected double donGia;
    public Sach(String tenSach, int soLuong, double donGia) {
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }
    @Override
    public double tinhThanhTien() {
        return soLuong * donGia;
    }
}