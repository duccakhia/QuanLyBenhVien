package quanLy;

import java.util.ArrayList;
import java.util.Scanner;

public class PhongBan {
    // Thuộc tính
    private String maPhongBan;
    private String tenPhongBan;
    private double nganSach;
    private double chiPhi;
    private ArrayList<NhanVien> leader;

    // Constructors
    public PhongBan() {
        this.leader = new ArrayList<>();
    }

    public PhongBan(String maPhongBan, String tenPhongBan, double nganSach) {
        this();
        this.maPhongBan = maPhongBan;
        this.tenPhongBan = tenPhongBan;
        this.nganSach = nganSach;
        this.chiPhi = 0;
    }

    // Phương thức nhập thông tin (có tham số Scanner để tái sử dụng)
    public void nhap(Scanner scanner) {
        System.out.println("=== NHẬP THÔNG TIN PHÒNG BAN ===");

        System.out.print("Nhập mã phòng ban: ");
        this.maPhongBan = scanner.nextLine();

        System.out.print("Nhập tên phòng ban: ");
        this.tenPhongBan = scanner.nextLine();

        System.out.print("Nhập ngân sách: ");
        this.nganSach = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer

        this.chiPhi = 0;
    }

    // Phương thức
    public void capNhatDanhSach(double nganSachMoi) {
        this.nganSach = nganSachMoi;
        System.out.println("Đã cập nhật ngân sách mới: " + nganSachMoi);
    }

    public void themChiPhi(double soTien) {
        if (soTien > 0) {
            this.chiPhi += soTien;
            System.out.println("Đã thêm chi phí: " + soTien);
            System.out.println("Tổng chi phí hiện tại: " + this.chiPhi);
        } else {
            System.out.println("Số tiền không hợp lệ!");
        }
    }

    // Phương thức hiển thị thông tin
    public void hienThi() {
        System.out.println("=== THÔNG TIN PHÒNG BAN ===");
        System.out.println("Mã phòng ban: " + this.maPhongBan);
        System.out.println("Tên phòng ban: " + this.tenPhongBan);
        System.out.println("Ngân sách: " + this.nganSach);
        System.out.println("Chi phí: " + this.chiPhi);
    }

    // Getter và Setter
    public String getMaPhongBan() {
        return maPhongBan;
    }

    public void setMaPhongBan(String maPhongBan) {
        this.maPhongBan = maPhongBan;
    }

    public String getTenPhongBan() {
        return tenPhongBan;
    }

    public void setTenPhongBan(String tenPhongBan) {
        this.tenPhongBan = tenPhongBan;
    }

    public double getNganSach() {
        return nganSach;
    }

    public void setNganSach(double nganSach) {
        this.nganSach = nganSach;
    }

    public double getChiPhi() {
        return chiPhi;
    }

    public void setChiPhi(double chiPhi) {
        this.chiPhi = chiPhi;
    }

    public ArrayList<NhanVien> getLeader() {
        return leader;
    }

    public void setLeader(ArrayList<NhanVien> leader) {
        this.leader = leader;
    }

    public void themLeader(NhanVien nv) {
        if (nv != null) {
            this.leader.add(nv);
            System.out.println("Đã thêm leader: " + nv.getNhanVienID());
        }
    }

    public void xoaLeader(NhanVien nv) {
        if (this.leader.remove(nv)) {
            System.out.println("Đã xóa leader: " + nv.getNhanVienID());
        } else {
            System.out.println("Không tìm thấy leader!");
        }
    }

    @Override
    public String toString() {
        return "PhongBan{" +
                "maPhongBan='" + maPhongBan + '\'' +
                ", tenPhongBan='" + tenPhongBan + '\'' +
                ", nganSach=" + nganSach +
                ", chiPhi=" + chiPhi +
                ", soLeader=" + leader.size() +
                '}';
    }
}