import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyHocSinh {

    private ArrayList<HocSinh> dsHocSinh = new ArrayList<>();

    // 1. Thêm
    public void themHocSinh(Scanner sc) {
        System.out.println("Nhap ID:");
        String id = sc.nextLine();

        if (timKiemHS(id).equals("")) {
            System.out.println("Nhap ten:");
            String ten = sc.nextLine();

            System.out.println("Nhap lop:");
            String lop = sc.nextLine();

            System.out.println("Nhap dia chi:");
            String dc = sc.nextLine();

            System.out.println("Nhap toan:");
            double toan = Double.parseDouble(sc.nextLine());

            System.out.println("Nhap ly:");
            double ly = Double.parseDouble(sc.nextLine());

            System.out.println("Nhap hoa:");
            double hoa = Double.parseDouble(sc.nextLine());

            HocSinh hs = new HocSinh(id, ten, lop, dc, toan, ly, hoa);
            dsHocSinh.add(hs);
        } else {
            System.out.println("Hoc sinh da ton tai!");
        }
    }

    // 2. Hiển thị
    public void hienThi() {
        if (dsHocSinh.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }

        for (HocSinh hs : dsHocSinh) {
            hs.displayInfo();
        }
    }

    // 3. Xóa
    public void xoa(Scanner sc) {
        System.out.println("Nhap ID can xoa:");
        String id = sc.nextLine();

        boolean found = false;

        for (HocSinh hs : dsHocSinh) {
            if (hs.getId().equals(id)) {
                dsHocSinh.remove(hs);
                System.out.println("Xoa thanh cong");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay!");
        }
    }

    // 4. Tìm theo ID
    public HocSinh timTheoID(String id) {
        for (HocSinh hs : dsHocSinh) {
            if (hs.getId().equals(id)) {
                return hs;
            }
        }
        return null;
    }

    // 5. DTB cao nhất
    public void dtbCaoNhat() {
        HocSinh max = dsHocSinh.get(0);

        for (HocSinh hs : dsHocSinh) {
            if (hs.getDTB() > max.getDTB()) {
                max = hs;
            }
        }

        max.displayInfo();
    }

    // 6. DTB thấp nhất
    public void dtbThapNhat() {
        HocSinh min = dsHocSinh.get(0);

        for (HocSinh hs : dsHocSinh) {
            if (hs.getDTB() < min.getDTB()) {
                min = hs;
            }
        }

        min.displayInfo();
    }

    // 7. Sắp xếp theo tên
    public void sapXepTheoTen() {
        dsHocSinh.sort((hs1, hs2) -> hs1.getHoTen().compareTo(hs2.getHoTen()));
        hienThi();
    }

    // 8. Cập nhật
    public void capNhat(Scanner sc) {
        System.out.println("Nhap ID can cap nhat:");
        String id = sc.nextLine();

        HocSinh hs = timTheoID(id);

        if (hs == null) {
            System.out.println("Khong tim thay!");
            return;
        }

        System.out.println("Nhap ten moi:");
        String ten = sc.nextLine();

        System.out.println("Nhap lop moi:");
        String lop = sc.nextLine();

        System.out.println("Nhap dia chi moi:");
        String dc = sc.nextLine();

        System.out.println("Nhap toan:");
        double toan = Double.parseDouble(sc.nextLine());

        System.out.println("Nhap ly:");
        double ly = Double.parseDouble(sc.nextLine());

        System.out.println("Nhap hoa:");
        double hoa = Double.parseDouble(sc.nextLine());

        HocSinh hsMoi = new HocSinh(id, ten, lop, dc, toan, ly, hoa);

        for (int i = 0; i < dsHocSinh.size(); i++) {
            if (dsHocSinh.get(i).getId().equals(id)) {
                dsHocSinh.set(i, hsMoi);
                break;
            }
        }

        System.out.println("Cap nhat thanh cong");
    }

    // 9. Tổng > 24
    public void tongLonHon24() {
        for (HocSinh hs : dsHocSinh) {
            if (hs.getTongDiem() > 24) {
                hs.displayInfo();
            }
        }
    }

    // 10. Tổng < 18
    public void tongNhoHon18() {
        for (HocSinh hs : dsHocSinh) {
            if (hs.getTongDiem() < 18) {
                hs.displayInfo();
            }
        }
    }

    // 11. Học sinh giỏi
    public void hocSinhGioi() {
        for (HocSinh hs : dsHocSinh) {
            if (hs.getDTB() > 8) {
                hs.displayInfo();
            }
        }
    }

    // kiểm tra trùng ID
    public String timKiemHS(String id) {
        for (HocSinh hs : dsHocSinh) {
            if (hs.getId().equals(id)) {
                return id;
            }
        }
        return "";
    }
}