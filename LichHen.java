package quanLy;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class LichHen {
    private String maLichHen;
    private Date thoiGian;
    private String lyDoKham;
    private String trangThai;
    private BacSi bacSi;
    private BenhNhan benhNhan;

    private Scanner scanner = new Scanner(System.in);
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public LichHen() {

    }

    public LichHen(String maLichHen, Date thoiGian, String lyDoKham, String trangThai,
                   BacSi bacSi, BenhNhan benhNhan) {
        this.maLichHen = maLichHen;
        this.thoiGian = thoiGian;
        this.lyDoKham = lyDoKham;
        this.trangThai = trangThai;
        this.bacSi = bacSi;
        this.benhNhan = benhNhan;
    }

    // Getter và Setter
    public String getMaLichHen() {
        return maLichHen;
    }

    public void setMaLichHen(String maLichHen) {
        this.maLichHen = maLichHen;
    }

    public Date getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(Date thoiGian) {
        this.thoiGian = thoiGian;
    }

    public String getLyDoKham() {
        return lyDoKham;
    }

    public void setLyDoKham(String lyDoKham) {
        this.lyDoKham = lyDoKham;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public BacSi getBacSi() {
        return bacSi;
    }

    public void setBacSi(BacSi bacSi) {
        this.bacSi = bacSi;
    }

    public BenhNhan getBenhNhan() {
        return benhNhan;
    }

    public void setBenhNhan(BenhNhan benhNhan) {
        this.benhNhan = benhNhan;
    }

    // Phương thức nhập thông tin
    public void nhap() {
        System.out.println("\n=== NHẬP THÔNG TIN LỊCH HẸN ===");

        System.out.print("Nhập mã lịch hẹn: ");
        this.maLichHen = scanner.nextLine();

        System.out.print("Nhập lý do khám: ");
        this.lyDoKham = scanner.nextLine();

        try {
            System.out.print("Nhập thời gian (dd/MM/yyyy HH:mm): ");
            String dateStr = scanner.nextLine();
            this.thoiGian = dateFormat.parse(dateStr);
        } catch (Exception e) {
            System.out.println("Định dạng ngày không đúng! Sử dụng ngày hiện tại.");
            this.thoiGian = new Date();
        }
        System.out.println("trạng thái lịch hẹn: ");
        this.trangThai = scanner.nextLine();
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("\n=== THÔNG TIN LỊCH HẸN ===");
        System.out.println("Mã lịch hẹn: " + maLichHen);
        System.out.println("Thời gian: " + dateFormat.format(thoiGian));
        System.out.println("Lý do khám: " + lyDoKham);
        System.out.println("Trạng thái: " + trangThai);

    }

    /* Hiển thị tất cả (static method hoặc trong class quản lý)
    public static void hienThiTatCa() {
        // Đây nên là phương thức trong QuanLyLichHen
        System.out.println("Phương thức này nên ở trong QuanLyLichHen");
    }
    */




}