package quanLy;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public abstract class quanTriVien extends NhanVien {
    private String quyenTruyCap;
    private ArrayList<PhongBan> phongBanQuanLy;
    Scanner scanner = new Scanner(System.in);

    public quanTriVien() {

    }

    public quanTriVien(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai, String nhanVienID, Date ngayBatDauLam, PhongBan phongBan, String quyenTruyCap, ArrayList<PhongBan> phongBanQuanLy, Scanner scanner) {
        super(personID, hoTen, ngaySinh, gioiTinh, diaChi, soDienThoai, nhanVienID, ngayBatDauLam, phongBan);
        this.quyenTruyCap = quyenTruyCap;
        this.phongBanQuanLy = phongBanQuanLy;
        this.scanner = scanner;
    }

    public String getQuyenTruyCap() {
        return quyenTruyCap;
    }

    public void setQuyenTruyCap(String quyenTruyCap) {
        this.quyenTruyCap = quyenTruyCap;
    }

    public ArrayList<PhongBan> getPhongBanQuanLy() {
        return phongBanQuanLy;
    }

    public void setPhongBanQuanLy(ArrayList<PhongBan> phongBanQuanLy) {
        this.phongBanQuanLy = phongBanQuanLy;
    }

    public void nhap(){
        super.nhap();
        System.out.println("nhập quyền truy cập của nhân viên");
        this.quyenTruyCap = System.console().readLine();
    }
    public void taoBaoCao(){}

    public void quanLyHeThong(){}

    public void tiepNhanThongBao(){}

    @Override
    public double tinhLuong(){
        double luongCoBan = 25000000;
        return luongCoBan * 1.5;
    }
}
