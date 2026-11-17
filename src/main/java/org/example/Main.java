
import java.util.ArrayList;
import java.util.Scanner;

abstract class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach(String maSach, String ngayNhap, double donGia,
                int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }
    public abstract double tinhThanhTien();
    public void xuatThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
class SachGiaoKhoa extends Sach {
    private String tinhTrang;
    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }
    @Override
    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Tinh trang: " + tinhTrang);
    }
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}
class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }
    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
    public double getDonGia() {
        return donGia;
    }
    @Override
    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Thue: " + thue);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SachGiaoKhoa> dsSachGiaoKhoa = new ArrayList<>();
        ArrayList<SachThamKhao> dsSachThamKhao = new ArrayList<>();
        System.out.print("Nhap so luong sach giao khoa: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap sach giao khoa thu " + (i + 1));
            System.out.print("Ma sach: ");
            String maSach = sc.nextLine();
            System.out.print("Ngay nhap (dd/MM/yyyy): ");
            String ngayNhap = sc.nextLine();
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();
            System.out.print("Tinh trang (Moi/Cu): ");
            String tinhTrang = sc.nextLine();
            SachGiaoKhoa sach = new SachGiaoKhoa(
                    maSach, ngayNhap, donGia, soLuong,
                    nhaXuatBan, tinhTrang
            );
            dsSachGiaoKhoa.add(sach);
        }
        System.out.print("\nNhap so luong sach tham khao: ");
        int m = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < m; i++) {
            System.out.println("\nNhap sach tham khao thu " + (i + 1));
            System.out.print("Ma sach: ");
            String maSach = sc.nextLine();
            System.out.print("Ngay nhap (dd/MM/yyyy): ");
            String ngayNhap = sc.nextLine();
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine());
            SachThamKhao sach = new SachThamKhao(
                    maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, thue
            );
            dsSachThamKhao.add(sach);
        }
        System.out.println("\n========== DANH SACH SACH GIAO KHOA ==========");
        for (SachGiaoKhoa sach : dsSachGiaoKhoa) {
            sach.xuatThongTin();
            System.out.println("-----------------------------");
        }
        System.out.println("\n========== DANH SACH SACH THAM KHAO ==========");
        for (SachThamKhao sach : dsSachThamKhao) {
            sach.xuatThongTin();
            System.out.println("-----------------------------");
        }

        double tongSachGiaoKhoa = 0;
        for (SachGiaoKhoa sach : dsSachGiaoKhoa) {
            tongSachGiaoKhoa += sach.tinhThanhTien();
        }

        double tongSachThamKhao = 0;
        for (SachThamKhao sach : dsSachThamKhao) {
            tongSachThamKhao += sach.tinhThanhTien();
        }

        System.out.println("\n========== TONG THANH TIEN ==========");
        System.out.println("Tong tien sach giao khoa: " + tongSachGiaoKhoa);
        System.out.println("Tong tien sach tham khao: " + tongSachThamKhao);
        double tongDonGia = 0;
        for (SachThamKhao sach : dsSachThamKhao) {
            tongDonGia += sach.getDonGia();
        }
        if (dsSachThamKhao.size() > 0) {
            double trungBinhDonGia = tongDonGia / dsSachThamKhao.size();
            System.out.println("Trung binh cong don gia sach tham khao: "
                    + trungBinhDonGia);
        } else {
            System.out.println("Khong co sach tham khao de tinh trung binh.");
        }
        System.out.println("\n========== SACH GIAO KHOA CUA NHA XUAT BAN X ==========");
        boolean timThay = false;
        for (SachGiaoKhoa sach : dsSachGiaoKhoa) {
            if (sach.getNhaXuatBan().equalsIgnoreCase("X")) {
                sach.xuatThongTin();
                System.out.println("-----------------------------");
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban X.");
        }

        sc.close();
    }
}
