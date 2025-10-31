
public class Khach extends Nguoi {

    private String loaiPhong;
    private int soNgayThue;

    public Khach() {
    }

    public Khach(String hoTen, int tuoi, String soCMND, String loaiPhong, int soNgayThue) {
        super(hoTen, tuoi, soCMND);
        this.loaiPhong = loaiPhong;
        this.soNgayThue = soNgayThue;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(String loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public int getSoNgayThue() {
        return soNgayThue;
    }

    public void setSoNgayThue(int soNgayThue) {
        this.soNgayThue = soNgayThue;
    }

    @Override
    public void thongTinThem() {
        System.out.println("Nhap loai phong (A/B/C):");
        this.loaiPhong = sc.nextLine();
        System.out.println("Nhap so ngay thue:");
        this.soNgayThue = sc.nextInt();
        sc.nextLine();
        // Consume newline
    }

    @Override
    public String xuatThongTin() {
        return super.xuatThongTin() + ", Loai phong: " + loaiPhong + ", "
                + "So ngay thue: " + soNgayThue;
    }

    @Override
    public String toString() {
        return "Ho ten: " + getHoTen() + ", Tuoi: " + getTuoi() + ", So CMND: "
                + getSoCMND() + ", Loai phong: " + getLoaiPhong() + ", "
                + "So ngay thue: " + getSoNgayThue();
    }
}
