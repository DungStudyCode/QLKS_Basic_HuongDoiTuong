
import java.util.Scanner;

public abstract class Nguoi {

    private int tuoi;
    private String hoTen, soCMND;
    Scanner sc = new Scanner(System.in);

    // Constructor mặc định
    public Nguoi() {
    }

    // Constructor có tham số
    public Nguoi(String hoTen, int tuoi, String soCMND) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.soCMND = soCMND;
    }

    // Getter và Setter
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }

    // Hàm nhập thông tin cá nhân
    public void nhapThongTin() {
        System.out.println("Nhap ho va ten:");
        this.hoTen = sc.nextLine();
        System.out.println("Nhap tuoi:");
        this.tuoi = sc.nextInt();
        sc.nextLine();
        // Consume newline
        System.out.println("Nhap so CMND:");
        this.soCMND = sc.nextLine();
    }

    // Hàm xuất thông tin cá nhân
    public String xuatThongTin() {
        return "Ho ten: " + hoTen + ", Tuoi: " + tuoi + ", So CMND: " + soCMND;
    }

    // Phương thức trừu tượng: duy trì tính nhất quán và mở rộng của đối tượng
    public abstract void thongTinThem();
}
