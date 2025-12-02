package quanLy;

import java.util.Date;
import java.util.Scanner;

public abstract class yTa extends NhanVien{
    String chungChi;
    String caLam;
    Scanner scanner = new Scanner(System.in);

    public yTa(){

    }


    public yTa(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai, String nhanVienID, Date ngayBatDauLam, PhongBan phongBan, String chungChi, String caLam, Scanner scanner) {
        super(personID, hoTen, ngaySinh, gioiTinh, diaChi, soDienThoai, nhanVienID, ngayBatDauLam, phongBan);
        this.chungChi = chungChi;
        this.caLam = caLam;
        this.scanner = scanner;
    }

    // Phương thức nhập thông tin
    public void nhap() {
        super.nhap(); // Gọi phương thức nhập của lớp cha
        // Thêm code nhập chungChi và caLam từ bàn phím
        System.out.print("Nhập chứng chỉ: ");
        this.chungChi = System.console().readLine();

        System.out.print("Nhập ca làm: ");
        this.caLam = System.console().readLine();
    }

    public void chamSocBenhNhan(){
        System.out.println("Y tá " + getNhanVienID() + " đang chăm sóc bệnh nhân");
    }

    // Ghi đè phương thức trừu tượng tính lương
    @Override
    public double tinhLuong() {
        // Logic tính lương cho y tá
        double luongCoBan = 5000000; // Lương cơ bản
        double phuCapCa = 0;

        // Phụ cấp theo ca làm
        switch (caLam.toUpperCase()) {
            case "CA_DEM":
                phuCapCa = 1000000;
                break;
            case "CA_CHIEU":
                phuCapCa = 500000;
                break;
            case "CA_SANG":
            default:
                phuCapCa = 300000;
                break;
        }

        // Phụ cấp theo chứng chỉ
        double phuCapChungChi = 0;
        if (chungChi.equals("CAO_CAP")) {
            phuCapChungChi = 2000000;
        } else if (chungChi.equals("TRUNG_CAP")) {
            phuCapChungChi = 1000000;
        }

        return luongCoBan + phuCapCa + phuCapChungChi;
    }

    // Thêm lịch làm việc
    public void themLich() {
        System.out.println("Thêm lịch làm việc cho y tá " + getNhanVienID());
        String ngay,thang,nam;
        System.out.println("Thêm lịch làm việc cho y tá " + getNhanVienID());
        System.out.println("nhập vào ngày cần thêm");
        ngay = scanner.nextLine();
        System.out.println("nhập vào tháng");
        thang = scanner.nextLine();
        System.out.println("nhập vào năm ");
        nam = scanner.nextLine();
    }

    // Xem thông báo
    public void xemThongBao() {
        System.out.println("Y tá " + getNhanVienID() + " đang xem thông báo");
    }

    public String getChungChi() {
        return chungChi;
    }

    public void setChungChi(String chungChi) {
        this.chungChi = chungChi;
    }

    public String getCaLam() {
        return caLam;
    }

    public void setCaLam(String caLam) {
        this.caLam = caLam;
    }

    // Phương thức hiển thị thông tin
    @Override
    public String toString() {
        return "YTa{" +
                "nhanVienID='" + getNhanVienID() + '\'' +
                ", ngayBatDauLam=" + getNgayBatDauLam() +
                ", chungChi='" + chungChi + '\'' +
                ", caLam='" + caLam + '\'' +
                ", phongBan=" + (getPhongBan() != null ? getPhongBan().getTenPhongBan() : "null") +
                '}';
    }
}
