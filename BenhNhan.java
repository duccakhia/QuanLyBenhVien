package quanLy;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
public class BenhNhan extends Person {
    private String maBenhNhan;
    private Date ngayNhapVien;
    private String lyDo;
    private String nguoiLienHe;
    private int soNgayNhapVien;
    private Double donGiaNgay = 20000.0;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    // constructor
    public BenhNhan(){

    }

    public BenhNhan(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai, Date ngayNhapVien, String maBenhNhan, String lyDo, String nguoiLienHe, int soNgayNhapVien, Double donGiaNgay) {
        super(personID, hoTen, ngaySinh, gioiTinh, diaChi, soDienThoai);
        this.ngayNhapVien = ngayNhapVien;
        this.maBenhNhan = maBenhNhan;
        this.lyDo = lyDo;
        this.nguoiLienHe = nguoiLienHe;
        this.soNgayNhapVien = soNgayNhapVien;
        this.donGiaNgay = donGiaNgay;
    }

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public Date getNgayNhapVien() {
        return ngayNhapVien;
    }

    public void setNgayNhapVien(Date ngayNhapVien) {
        this.ngayNhapVien = ngayNhapVien;
    }

    public String getLyDo() {
        return lyDo;
    }

    public void setLyDo(String lyDo) {
        this.lyDo = lyDo;
    }

    public String getNguoiLienHe() {
        return nguoiLienHe;
    }

    public void setNguoiLienHe(String nguoiLienHe) {
        this.nguoiLienHe = nguoiLienHe;
    }

    public int getSoNgayNhapVien() {
        return soNgayNhapVien;
    }

    public void setSoNgayNhapVien(int soNgayNhapVien) {
        this.soNgayNhapVien = soNgayNhapVien;
    }

    public Double getDonGiaNgay() {
        return donGiaNgay;
    }

    public void setDonGiaNgay(Double donGiaNgay) {
        this.donGiaNgay = donGiaNgay;
    }

    public double tinhTien(){
        try {
            // Kiểm tra null và giá trị hợp lệ
            if (donGiaNgay == null) {
                donGiaNgay = 20000.0;
            }

            if (soNgayNhapVien < 0) {
                soNgayNhapVien = 0;
            }

            return soNgayNhapVien * donGiaNgay;
        } catch (Exception e) {
            System.out.println("Lỗi tính tiền: " + e.getMessage());
            return 0.0;
        }
    }

    // Phương thức nhập thông tin
    public void nhap() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập mã bệnh nhân: ");
        this.maBenhNhan = scanner.nextLine();

        System.out.print("Nhập lý do nhập viện: ");
        this.lyDo = scanner.nextLine();

        System.out.print("Nhập người liên hệ: ");
        this.nguoiLienHe = scanner.nextLine();

        System.out.println("sô ngày nhập viên");
        this.soNgayNhapVien = scanner.nextInt();

        // Mặc định ngày nhập viện là ngày hiện tại
        this.ngayNhapVien = new Date();

        System.out.println("Đã nhập thông tin bệnh nhân thành công!");
    }

    // Phương thức xem hồ sơ bệnh án (SỬA LẠI để hiển thị đẹp hơn)
    public void xemHoSoBenhAn() {
        System.out.println("\n=== HỒ SƠ BỆNH ÁN ===");
        System.out.println("Mã bệnh nhân: " + getMaBenhNhan());
        System.out.println("Ngày nhập viện: " + dateFormat.format(ngayNhapVien));
        System.out.println("Lý do nhập viện: " + getLyDo());
        System.out.println("Người liên hệ: " + getNguoiLienHe());
        System.out.println("Số ngày nhập viện: " + soNgayNhapVien);
        System.out.println("Đơn giá/ngày: " + donGiaNgay + " VND");
        System.out.println("Tổng tiền: " + tinhTien() + " VND");
        System.out.println("-----------------------------------");
    }

    // Phương thức tính và hiển thị viện phí
    public void hienThiVienPhi() {
        System.out.println("\n=== VIỆN PHÍ BỆNH NHÂN ===");

        // Kiểm tra xem bệnh nhân có null không
        if (getHoTen() == null || getHoTen().isEmpty()) {
            System.out.println("Họ tên bệnh nhân: Chưa có thông tin");
        } else {
            System.out.println("Họ tên bệnh nhân: " + getHoTen());
        }

        System.out.println("Mã bệnh nhân: " + getMaBenhNhan());
        System.out.println("Số ngày: " + soNgayNhapVien);
        System.out.println("Đơn giá/ngày: " + donGiaNgay + " VND");
        System.out.println("Tổng tiền: " + tinhTien() + " VND");
        System.out.println("-----------------------------------");
    }


    @Override
    public String toString() {
        return "BenhNhan{" +
                "maBenhNhan='" + maBenhNhan + '\'' +
                ", ngayNhapVien=" + ngayNhapVien +
                ", lyDo='" + lyDo + '\'' +
                ", nguoiLienHe='" + nguoiLienHe + '\'' +
                ", soNgayNhapVien=" + soNgayNhapVien +
                ", donGiaNgay=" + donGiaNgay +
                ", dateFormat=" + dateFormat +
                '}';
    }
}