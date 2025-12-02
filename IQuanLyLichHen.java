package quanLy;

import java.util.*;

public class IQuanLyLichHen implements ILichHen {
    private List<LichHen> danhSachLichHen;
    private int counter;

    // Thuộc tính cho ILichHen
    private String trangThai;
    private Date thoiGian;
    private String maLichHen;
    private BacSi bacSi;
    private BenhNhan benhNhan;
    private String lyDoKham;

    // Constructor
    public IQuanLyLichHen() {
        this.danhSachLichHen = new ArrayList<>();
        this.counter = 1;
        this.trangThai = "Chờ xác nhận";
        this.maLichHen = "QL000";
    }

    // Getter cho danh sách
    public List<LichHen> getDanhSachLichHen() {
        return danhSachLichHen;
    }

    // ========== CÁC PHƯƠNG THỨC QUẢN LÝ ==========

    // Hiển thị tất cả lịch hẹn
    public void hienThiTatCaLichHen() {
        if (danhSachLichHen.isEmpty()) {
            System.out.println("Danh sách lịch hẹn rỗng!");
            return;
        }

        System.out.println("\n========== DANH SÁCH LỊCH HẸN ==========");
        System.out.println("Tổng số lịch hẹn: " + danhSachLichHen.size());
        System.out.println("----------------------------------------");

        for (LichHen lichHen : danhSachLichHen) {
            lichHen.hienThiThongTin();
        }
    }

    // Tạo mã lịch hẹn tự động
   /* public String taoMaLichHen() {
        String ma = "LH" + String.format("%03d", counter);
        counter++;
        return ma;
    }*/

    // Thêm lịch hẹn mới
    public void themLichHen(LichHen lichHen) {
        if (lichHen == null) {
            System.out.println("Lịch hẹn không hợp lệ!");
            return;
        }

        // Kiểm tra trùng mã
        for (LichHen lh : danhSachLichHen) {
            if (lh.getMaLichHen().equals(lichHen.getMaLichHen())) {
                System.out.println("Mã lịch hẹn đã tồn tại!");
                return;
            }
        }
        danhSachLichHen.add(lichHen);
        System.out.println("Thêm lịch hẹn thành công!");
    }

    // Xóa lịch hẹn
    public void xoaLichHen(String maLichHen) {
        Iterator<LichHen> iterator = danhSachLichHen.iterator();
        while (iterator.hasNext()) {
            LichHen lichHen = iterator.next();
            if (lichHen.getMaLichHen().equals(maLichHen)) {
                iterator.remove();
                System.out.println("Xóa lịch hẹn thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy lịch hẹn với mã: " + maLichHen);
    }

    // Tìm kiếm lịch hẹn
    public LichHen timKiemLichHen(String maLichHen) {
        for (LichHen lichHen : danhSachLichHen) {
            if (lichHen.getMaLichHen().equals(maLichHen)) {
                return lichHen;
            }
        }
        System.out.println("Không tìm thấy lịch hẹn với mã: " + maLichHen);
        return null;
    }

    // Xác nhận lịch hẹn cụ thể
    public void xacNhanLichHen(String maLichHen) {
        LichHen lichHen = timKiemLichHen(maLichHen);
        if (lichHen != null) {
            if (lichHen.getTrangThai().equals("Chờ xác nhận")) {
                lichHen.setTrangThai("Đã xác nhận");
                System.out.println("Lịch hẹn " + maLichHen + " đã được xác nhận!");

                // Gửi thông báo
                System.out.println("\n=== THÔNG BÁO XÁC NHẬN ===");
                System.out.println("Lịch hẹn của bạn đã được xác nhận:");
                System.out.println("Thời gian: " + lichHen.getThoiGian());

            } else {
                System.out.println("Lịch hẹn không ở trạng thái chờ xác nhận!");
            }
        }
    }

    // Hủy lịch hẹn cụ thể
    public void huyLichHen(String maLichHen) {
        LichHen lichHen = timKiemLichHen(maLichHen);
        if (lichHen != null) {
            if (!lichHen.getTrangThai().equals("Đã hủy")) {
                lichHen.setTrangThai("Đã hủy");
                System.out.println("Lịch hẹn " + maLichHen + " đã bị hủy!");

                // Gửi thông báo
                System.out.println("\n=== THÔNG BÁO HỦY ===");
                System.out.println("Kính gửi: " +
                        (lichHen.getBenhNhan() != null ? lichHen.getBenhNhan().getHoTen() : "Bệnh nhân"));
                System.out.println("Lịch hẹn của bạn đã bị hủy:");
                System.out.println("Mã: " + lichHen.getMaLichHen());
                System.out.println("Thời gian: " + lichHen.getThoiGian());
            } else {
                System.out.println("Lịch hẹn đã bị hủy trước đó!");
            }
        }
    }

    // Sửa đổi lịch hẹn
    public void suaDoiLichHen(String maLichHen) {
        LichHen lichHen = timKiemLichHen(maLichHen);
        if (lichHen != null) {
            if (lichHen.getTrangThai().equals("Chờ xác nhận")) {
                System.out.println("Lịch hẹn " + maLichHen + " có thể chỉnh sửa.");
                // Cho phép nhập lại thông tin
                lichHen.nhap();
            } else {
                System.out.println("Lịch hẹn đã được xác nhận hoặc hủy, không thể chỉnh sửa.");
            }
        }
    }

    // Thống kê lịch hẹn
    public void thongKeLichHen() {
        System.out.println("\n=== THỐNG KÊ LỊCH HẸN ===");
        System.out.println("Tổng số lịch hẹn: " + danhSachLichHen.size());

        int choXacNhan = 0;
        int daXacNhan = 0;
        int daHuy = 0;

        for (LichHen lh : danhSachLichHen) {
            switch (lh.getTrangThai()) {
                case "Chờ xác nhận":
                    choXacNhan++;
                    break;
                case "Đã xác nhận":
                    daXacNhan++;
                    break;
                case "Đã hủy":
                    daHuy++;
                    break;
            }
        }

        System.out.println("- Chờ xác nhận: " + choXacNhan);
        System.out.println("- Đã xác nhận: " + daXacNhan);
        System.out.println("- Đã hủy: " + daHuy);
        System.out.println("--------------------------");
    }

    // Lọc theo trạng thái
    public List<LichHen> locTheoTrangThai(String trangThai) {
        List<LichHen> ketQua = new ArrayList<>();
        for (LichHen lichHen : danhSachLichHen) {
            if (lichHen.getTrangThai().equals(trangThai)) {
                ketQua.add(lichHen);
            }
        }
        return ketQua;
    }

    // ========== TRIỂN KHAI CÁC PHƯƠNG THỨC TỪ ILichHen ==========

    @Override
    public void xacNhan() {
        // Xác nhận cho chính đối tượng IQuanLyLichHen
        if (this.trangThai.equals("Chờ xác nhận")) {
            this.trangThai = "Đã xác nhận";
            System.out.println("Hệ thống quản lý đã được xác nhận!");
            thongBaoXacNhan();
        } else {
            System.out.println("Hệ thống không ở trạng thái chờ xác nhận!");
        }
    }

    @Override
    public void huy() {
        // Hủy cho chính đối tượng IQuanLyLichHen
        if (!this.trangThai.equals("Đã hủy")) {
            this.trangThai = "Đã hủy";
            System.out.println("Hệ thống quản lý đã bị hủy!");
            thongBaohuy();
        } else {
            System.out.println("Hệ thống đã bị hủy trước đó!");
        }
    }


    @Override
    public String getTrangThai() {
        return this.trangThai;
    }

    @Override
    public boolean suaDoi() {
        // Kiểm tra xem hệ thống có thể sửa đổi không
        if (this.trangThai.equals("Chờ xác nhận")) {
            System.out.println("Hệ thống có thể chỉnh sửa cấu hình.");
            return true;
        } else {
            System.out.println("Hệ thống đã được xác nhận hoặc hủy, không thể chỉnh sửa.");
            return false;
        }
    }

    @Override
    public void thongBaoXacNhan() {
        System.out.println("\n=== THÔNG BÁO XÁC NHẬN HỆ THỐNG ===");
        System.out.println("Hệ thống quản lý lịch hẹn đã được xác nhận!");
        System.out.println("Tất cả chức năng đã sẵn sàng hoạt động.");
        System.out.println("Số lượng lịch hẹn hiện có: " + danhSachLichHen.size());
        System.out.println("-----------------------------------");
    }

    @Override
    public void thongBaohuy() {
        System.out.println("\n=== THÔNG BÁO HỦY HỆ THỐNG ===");
        System.out.println("Hệ thống quản lý lịch hẹn đã bị hủy!");
        System.out.println("Mọi chức năng sẽ tạm ngừng hoạt động.");
        System.out.println("Vui lòng liên hệ quản trị viên.");
        System.out.println("-----------------------------------");
    }

    // ========== CÁC PHƯƠNG THỨC BỔ SUNG ==========

    // Đếm số lịch hẹn theo bệnh nhân
    public int demLichHenTheoBenhNhan(String maBenhNhan) {
        int count = 0;
        for (LichHen lichHen : danhSachLichHen) {
            if (lichHen.getBenhNhan() != null &&
                    lichHen.getBenhNhan().getMaBenhNhan().equals(maBenhNhan)) {
                count++;
            }
        }
        return count;
    }

    // Hiển thị lịch hẹn theo bệnh nhân
    public void hienThiLichHenTheoBenhNhan(String maBenhNhan) {
        System.out.println("\n=== LỊCH HẸN CỦA BỆNH NHÂN " + maBenhNhan + " ===");
        boolean found = false;

        for (LichHen lichHen : danhSachLichHen) {
            if (lichHen.getBenhNhan() != null &&
                    lichHen.getBenhNhan().getMaBenhNhan().equals(maBenhNhan)) {
                lichHen.hienThiThongTin();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy lịch hẹn cho bệnh nhân này.");
        }
    }

    // Kiểm tra xem mã lịch hẹn có tồn tại không
    public boolean tonTaiMaLichHen(String maLichHen) {
        for (LichHen lichHen : danhSachLichHen) {
            if (lichHen.getMaLichHen().equals(maLichHen)) {
                return true;
            }
        }
        return false;
    }

    // Xóa tất cả lịch hẹn đã hủy
    public void xoaTatCaLichHenDaHuy() {
        int countBefore = danhSachLichHen.size();
        danhSachLichHen.removeIf(lichHen -> lichHen.getTrangThai().equals("Đã hủy"));
        int countAfter = danhSachLichHen.size();
        System.out.println("Đã xóa " + (countBefore - countAfter) + " lịch hẹn đã hủy.");
    }
}