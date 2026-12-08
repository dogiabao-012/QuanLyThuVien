import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        danhSachSach.add(new SachGiaoKhoa("Toan 1", 10, 15000));
        danhSachSach.add(new SachGiaoKhoa("Van 1", 5, 20000));
        danhSachSach.add(new SachThamKhao("Tin hoc", 8, 30000));
        danhSachSach.add(new SachThamKhao("Tieng Anh", 4, 50000));
        double tongTien = 0;
        for (Sach s : danhSachSach) {
            tongTien += s.tinhThanhTien();
        }
        System.out.println("Tong tien tat ca sach trong thu vien: "
                + tongTien + " VND");
    }
}