
public class Main {
    public static void main(String[] args) {
        SachGiaoKhoa sgk = new SachGiaoKhoa();
        SachThamKhao stk = new SachThamKhao();

        System.out.println("Sach giao khoa: " + sgk.tinhThanhTien());
        System.out.println("Sach tham khao: " + stk.tinhThanhTien());
    }
}
