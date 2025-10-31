
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        KhachSan khachSan = new KhachSan();
        int chon;

        System.out.println("CHUONG TRINH QUAN LI KHACH SAN");
        do {
            Menu();
            System.out.println("Hay chon chuc nang (tu 1-8):");
            chon = sc.nextInt();
            sc.nextLine();
            // Consume newline

            switch (chon) {
                case 1 ->
                    khachSan.nhapDS_BanPhim();
                case 2 ->
                    khachSan.hienThiDS();
                case 3 ->
                    khachSan.xoaKhach();
                case 4 ->
                    khachSan.tinhTienThue();
                case 5 ->
                    khachSan.timKhach();
                case 6 -> {
                    System.out.print("Nhap ten file de luu danh sach: ");
                    String tenFile = sc.nextLine();
                    khachSan.luuDanhSachKhachToFile(tenFile);
                }
                case 7 -> {
                    System.out.print("Nhap ten file de nhap danh sach: ");
                    String tenFile = sc.nextLine();
                    try {
                        khachSan.nhapDS_tuFile(tenFile);
                    } catch (FileNotFoundException e) {
                        System.out.println("Loi doc  file: " + e.getMessage());
                    }
                }
                case 8 ->
                    System.out.println("Hen gap lai!");
                default ->
                    System.out.println("Chon sai, vui long chon tu 1->8.");
            }
        } while (chon != 8);
    }

    static void Menu() {
        System.out.println("1. Them khach tu ban phim");
        System.out.println("2. Hien thi danh sach khach hang");
        System.out.println("3. Xoa khach theo so CMND");
        System.out.println("4. Tinh tien thue phong");
        System.out.println("5. Tim khach theo so CMND");
        System.out.println("6. Luu danh sach khach hang vao file");
        System.out.println("7. Nhap danh sach khach hang tu file");
        System.out.println("8. Thoat");
    }
}
