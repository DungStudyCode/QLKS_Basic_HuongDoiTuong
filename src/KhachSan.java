
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {

    private KhachSan khachSan;

    private ArrayList<Khach> dsKhachHang = new ArrayList<>();
    // Khởi tạo ArrayList chứa các khách hàng
    private Scanner sc = new Scanner(System.in);

    // Nhập thông tin khách từ bàn phím
    public void nhapDS_BanPhim() {
        System.out.print("Nhap so luong khach: ");
        int soKhach = sc.nextInt();
        sc.nextLine();
        // Consume newline
        for (int i = 0; i < soKhach; i++) {
            System.out.print("Nhap ho ten: ");
            String hoTen = sc.nextLine();
            System.out.print("Nhap tuoi: ");
            int tuoi = sc.nextInt();
            sc.nextLine();
            // Consume newline
            System.out.print("Nhap so CMND: ");
            String soCMND = sc.nextLine();
            System.out.print("Nhap loai phong (A/B/C): ");
            String loaiPhong = sc.nextLine();
            System.out.print("Nhap so ngay thue: ");
            int soNgayThue = sc.nextInt();
            sc.nextLine();
            // Consume newline
            Khach khach = new Khach(hoTen, tuoi, soCMND, loaiPhong, soNgayThue);
            dsKhachHang.add(khach);
        }
    }

    // Hiển thị danh sách khách hàng
    public void hienThiDS() {
        System.out.println("Danh sach thong tin khach hang:");
        for (Khach khach : dsKhachHang) {
            System.out.println(khach.toString());
        }
    }

    // Xóa khách theo số CMND
    public void xoaKhach() {
        System.out.print("Nhap so CMND cua khach can xoa: ");
        String soCMND = sc.nextLine();
        dsKhachHang.removeIf(khach -> khach.getSoCMND().equals(soCMND));
        System.out.println("Da xoa khach so CMND: "+ soCMND);
    }
    // Tính tiền thue phòng
    public void tinhTienThue() {
        System.out.print("Nhap so CMND cua khach can tinh tien: ");
        String soCMND = sc.nextLine();
        for (Khach khach : dsKhachHang) {
            if (khach.getSoCMND().equals(soCMND)) {
                int soNgay = khach.getSoNgayThue();
                double giaPhong;

                switch (khach.getLoaiPhong()) {
                    case "A" ->
                        giaPhong = 500;
                    case "B" ->
                        giaPhong = 300;
                    case "C" ->
                        giaPhong = 100;
                    default -> {
                        System.out.println("Loai phong khong hop le");
                        return;
                    }
                }

                double tien = soNgay * giaPhong;
                System.out.println("So tien thue phong: " + tien);
                return;
            }
        }
        System.out.println("Khong tim thay khach voi so CMND: " + soCMND);
    }

    // Tìm khách theo số CMND
    public void timKhach() {
        System.out.print("Nhap so CMND cua khach can tim: ");
        String soCMND = sc.nextLine();
        for (Khach khach : dsKhachHang) {
            if (khach.getSoCMND().equals(soCMND)) {
                System.out.println(khach);
                return;
            }
        }
        System.out.println("Khong tim thay khach voi so CMND: " + soCMND);
    }

    // Lưu danh sách khách hàng vào file
    public void luuDanhSachKhachToFile(String tenFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tenFile))) {
            for (Khach khach : dsKhachHang) {
                writer.write(khach.toString());
                writer.newLine();
                // Xuống dòng sau mỗi khách hàng
            }
            System.out.println("Danh sach da duoc luu xuong file: " + tenFile);
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    // Nhập thông tin khách hàng từ file
    public void nhapDS_tuFile(String tenFile) throws FileNotFoundException {
        File fin = new File(tenFile);
        Scanner scFile = new Scanner(fin);
        while (scFile.hasNextLine()) {
            String dong = scFile.nextLine();
            String[] A = dong.split(",");
            if (A.length == 5) {
                try {
                    String hoTen = A[0].trim();
                    int tuoi = Integer.parseInt(A[1].trim());
                    String soCMND = A[2].trim();
                    String loaiPhong = A[3].trim();
                    int soNgayThue = Integer.parseInt(A[4].trim());

                    // Kiểm tra dữ liệu hợp lệ trước khi thêm vào danh sách
                    if (!hoTen.isEmpty() && tuoi > 0 && !soCMND.isEmpty()
                            && !loaiPhong.isEmpty() && soNgayThue > 0) {
                        Khach khach = new Khach(hoTen, tuoi, soCMND,
                                loaiPhong, soNgayThue);
                        dsKhachHang.add(khach);
                    } else {
                        System.out.println("Du lieu khong hop le o dong: " + dong);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(dong);
                }
            } else {
                System.out.println("Du lieu khong hop le o dong: " + dong);
            }
        }
        System.out.println("Da nhap danh sach khach hang tu file: " + tenFile);
    }

}
