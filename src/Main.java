import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QuanLyHocSinh qlhs = new QuanLyHocSinh();
        int choice;

        do {
            System.out.println("\n===== MENU QUAN LY HOC SINH =====");
            System.out.println("1. Them hoc sinh");
            System.out.println("2. Hien thi danh sach hoc sinh");
            System.out.println("3. Xoa hoc sinh theo ID");
            System.out.println("4. Tim hoc sinh theo ID");
            System.out.println("5. Hoc sinh co DTB cao nhat");
            System.out.println("6. Hoc sinh co DTB thap nhat");
            System.out.println("7. Sap xep hoc sinh theo ten");
            System.out.println("8. Cap nhat thong tin hoc sinh");
            System.out.println("9. Hien thi hoc sinh tong diem > 24");
            System.out.println("10. Hien thi hoc sinh tong diem < 18");
            System.out.println("11. Hien thi hoc sinh gioi (DTB > 8)");
            System.out.println("0. Thoat");

            System.out.print("Nhap lua chon: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    qlhs.themHocSinh(sc);
                    break;
                case 2:
                    qlhs.hienThi();
                    break;
                case 3:
                    qlhs.xoa(sc);
                    break;
                case 4:
                    System.out.println("Nhap ID can tim:");
                    String id = sc.nextLine();
                    HocSinh hs = qlhs.timTheoID(id);
                    if (hs != null) {
                        hs.displayInfo();
                    } else {
                        System.out.println("Khong tim thay hoc sinh!");
                    }
                    break;
                case 5:
                    qlhs.dtbCaoNhat();
                    break;
                case 6:
                    qlhs.dtbThapNhat();
                    break;
                case 7:
                    qlhs.sapXepTheoTen();
                    break;
                case 8:
                    qlhs.capNhat(sc);
                    break;
                case 9:
                    qlhs.tongLonHon24();
                    break;
                case 10:
                    qlhs.tongNhoHon18();
                    break;
                case 11:
                    qlhs.hocSinhGioi();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh. Hen gap lai!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);

    }
}