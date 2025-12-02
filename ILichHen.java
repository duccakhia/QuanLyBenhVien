package quanLy;

import java.util.Date;  // THÊM IMPORT NÀY

public interface ILichHen {
    // Các phương thức quản lý lịch hẹn
    void xacNhan();
    void huy();
    String getTrangThai();
    boolean suaDoi();
    void thongBaoXacNhan();
    void thongBaohuy();
}