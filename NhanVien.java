package quanLy;

import java.util.Date;

public abstract class NhanVien extends Person{
    protected String nhanVienID;
    protected Date ngayBatDauLam;
    protected PhongBan phongBan;

    // constructor
    public NhanVien() {
    }

    public NhanVien(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai, String nhanVienID, Date ngayBatDauLam, PhongBan phongBan) {
        super(personID, hoTen, ngaySinh, gioiTinh, diaChi, soDienThoai);
        this.nhanVienID = nhanVienID;
        this.ngayBatDauLam = ngayBatDauLam;
        this.phongBan = phongBan;
    }

    // phuong thuc
    public void nhap(){
        System.out.println("nhap vao thong tin cua nhan vien");
    }

    public String lichTrinh(){
        return("lich trinh lam viec cua nhan vien"+nhanVienID);
    }

    //phuong thuc abstract
    public abstract double tinhLuong();

    //getter setter
    public String getNhanVienID(){
        return nhanVienID;
    }
    public void setNhanVienID(String nhanVienID){
        this.nhanVienID = nhanVienID;
    }

    public Date getNgayBatDauLam(){
        return ngayBatDauLam;
    }

    public void setNgayBatDauLam(Date ngayBatDauLam){
        this.ngayBatDauLam = ngayBatDauLam;
    }

    public PhongBan getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(PhongBan phongBan){
        this.phongBan = phongBan;
    }
    @Override
    public String toString() {
        return "NhanVien{" +
                "nhanVienID='" + nhanVienID + '\'' +
                ", ngayBatDauLam=" + ngayBatDauLam +
                ", phongBan=" + (phongBan != null ? phongBan.getTenPhongBan() : "null") +
                '}';
    }
}

