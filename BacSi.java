package quanLy;

import java.util.Date;
import java.util.Scanner;

public abstract class BacSi extends NhanVien {
    private String maBacSi;
    private String tenBacSi;
    private String chuyenKhoa;
    private String chungChi;
    private String caLam;
    Scanner scanner = new Scanner(System.in);

    public BacSi(){

    }

    public BacSi(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai, String nhanVienID, Date ngayBatDauLam, PhongBan phongBan, String maBacSi, String tenBacSi, String chuyenKhoa, String chungChi, String caLam, Scanner scanner) {
        super(personID, hoTen, ngaySinh, gioiTinh, diaChi, soDienThoai, nhanVienID, ngayBatDauLam, phongBan);
        this.maBacSi = maBacSi;
        this.tenBacSi = tenBacSi;
        this.chuyenKhoa = chuyenKhoa;
        this.chungChi = chungChi;
        this.caLam = caLam;
        this.scanner = scanner;
    }

    public void nhap(){
        super.nhap();
        System.out.print("Nhập mã bác sĩ: ");
        this.maBacSi = System.console().readLine();

        System.out.print("Nhập tên bác sĩ: ");
        this.tenBacSi = System.console().readLine();

        System.out.println("nhập chuyên khoa: ");
        this.chuyenKhoa = System.console().readLine();

        System.out.print("Nhập chứng chỉ: ");
        this.chungChi = System.console().readLine();
    }

    // Thêm lịch làm việc
    public void themLich() {
        String ngay,thang,nam;
        System.out.println("Thêm lịch làm việc cho y tá " + getNhanVienID());
        System.out.println("nhập vào ngày cần thêm");
        ngay = scanner.nextLine();
        System.out.println("nhập vào tháng");
        thang = scanner.nextLine();
        System.out.println("nhập vào năm ");
        nam = scanner.nextLine();


    }
    // Ghi đè phương thức trừu tượng tính lương
    @Override
    public double tinhLuong() {
        // Logic tính lương cho y tá
        double luongCoBan = 10000000; // Lương cơ bản
        double phuCapCa = 0;

        // Phụ cấp theo ca làm
        switch (caLam.toUpperCase()) {
            case "CA_DEM":
                phuCapCa = 1200000;
                break;
            case "CA_CHIEU":
                phuCapCa = 700000;
                break;
            case "CA_SANG":
            default:
                phuCapCa = 500000;
                break;
        }

        // Phụ cấp theo chứng chỉ
        double phuCapChungChi = 0;
        if (chungChi.equals("CAO_CAP")) {
            phuCapChungChi = 3000000;
        } else if (chungChi.equals("TRUNG_CAP")) {
            phuCapChungChi = 2000000;
        }

        return luongCoBan + phuCapCa + phuCapChungChi;
    }

}
