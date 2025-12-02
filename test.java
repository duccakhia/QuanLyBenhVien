package quanLy;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class test {
    private static Scanner scanner = new Scanner(System.in);

    // Các đối tượng quản lý
    private static IquanLyHoSoBenhAn quanLyHSBA;
    private static IQuanLyLichHen quanLyLH;

    // Danh sách để lưu dữ liệu
    private static ArrayList<BenhNhan> dsBenhNhan = new ArrayList<>();
    private static ArrayList<PhongBan> dsPhongBan = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== CHÀO MỪNG ĐẾN HỆ THỐNG QUẢN LÝ BỆNH VIỆN ===");

        // Khởi tạo các đối tượng quản lý
        quanLyHSBA = new IquanLyHoSoBenhAn();
        quanLyLH = new IQuanLyLichHen();


        // Chạy menu chính
        chayMenuChinh();

        scanner.close();
        System.out.println("Cảm ơn đã sử dụng chương trình!");
    }


    // MENU CHÍNH
    private static void chayMenuChinh() {
        int luaChon;
        do {
            System.out.println("\n========== MENU CHÍNH ==========");
            System.out.println("1. Quản lý Bệnh nhân"); //ok
            System.out.println("2. Quản lý Hồ sơ bệnh án");//ok
            System.out.println("3. Quản lý Lịch hẹn");  //ok
            System.out.println("4. Quản lý Phòng ban"); //ok
            System.out.println("5. Xem thống kê");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng: ");

            luaChon = scanner.nextInt();
            scanner.nextLine(); // Xóa bộ nhớ đệm

            switch (luaChon) {
                case 1:
                    menuBenhNhan();
                    break;
                case 2:
                    menuHoSoBenhAn();
                    break;
                case 3:
                    menuLichHen();
                    break;
                case 4:
                    menuPhongBan();
                    break;
                case 5:
                    xemThongKe();
                    break;
                case 0:
                    System.out.println("Đang thoát...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Chọn lại.");
            }
        } while (luaChon != 0);
    }

    // ========== MENU BỆNH NHÂN ==========
    private static void menuBenhNhan() {
        int luaChon;

        do {
            System.out.println("\n--- QUẢN LÝ BỆNH NHÂN ---");
            System.out.println("1. Thêm bệnh nhân mới");
            System.out.println("2. Hiển thị danh sách bệnh nhân");
            System.out.println("3. Tính viện phí");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            luaChon = scanner.nextInt();
            scanner.nextLine();

            switch (luaChon) {
                case 1:
                    themBenhNhan();
                    break;
                case 2:
                    hienThiBenhNhan();
                    break;
                case 3:
                    tinhVienPhi();
                    break;
                case 0:
                    System.out.println("Quay lại menu chính...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }

    private static void themBenhNhan() {
        System.out.println("\n--- NHẬP THÔNG TIN BỆNH NHÂN MỚI ---");

        BenhNhan bn = new BenhNhan();
        bn.nhap();

        dsBenhNhan.add(bn);
        System.out.println(" Đã thêm bệnh nhân thành công!");
    }

    private static void hienThiBenhNhan() {
        if (dsBenhNhan.isEmpty()) {
            System.out.println(" Danh sách bệnh nhân trống!");
            return;
        }

        System.out.println("\n--- DANH SÁCH BỆNH NHÂN ---");
        System.out.println("Số lượng: " + dsBenhNhan.size()); // sô lượng bênh nhân
        System.out.println("---------------------------");

        for (int i = 0; i < dsBenhNhan.size(); i++) {
            System.out.println("Bệnh nhân " + (i + 1) + ":");
            dsBenhNhan.get(i).xemHoSoBenhAn();
        }
    }

    private static void tinhVienPhi() {
        if (dsBenhNhan.isEmpty()) {
            System.out.println("Không có bệnh nhân nào");
            return;
        }

        System.out.print("Nhập mã bệnh nhân cần tính tiền: ");
        String maBN = scanner.nextLine();

        System.out.println("nhập số ngày mà bệnh nhân đó nhập viện");
        int soNgay = scanner.nextInt();
        for (BenhNhan bn : dsBenhNhan) {
            if (bn.getMaBenhNhan().equals(maBN)) {
                System.out.println("Tiền viện phí của bệnh nhân " + bn.getHoTen() + ":");
                System.out.println("Số ngày: " + bn.getSoNgayNhapVien());
                System.out.println("Đơn giá/ngày: " + bn.getDonGiaNgay() + " VND");
                System.out.println("Tổng tiền: " + bn.tinhTien() + " VND");
                return;
            }
        }

        System.out.println(" Không tìm thấy bệnh nhân với mã: " + maBN);
    }

    // ========== MENU HỒ SƠ BỆNH ÁN ==========
    private static void menuHoSoBenhAn() {
        int luaChon;

        do {
            System.out.println("\n--- QUẢN LÝ HỒ SƠ BỆNH ÁN ---");
            System.out.println("1. Thêm hồ sơ mới");
            System.out.println("2. Hiển thị tất cả hồ sơ");
            System.out.println("3. Tìm kiếm hồ sơ");
            System.out.println("4. Xóa hồ sơ");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            luaChon = scanner.nextInt();
            scanner.nextLine();

            switch (luaChon) {
                case 1:
                    themHoSoBenhAn();
                    break;
                case 2:
                    quanLyHSBA.hienThiTatCa();
                    break;
                case 3:
                    timHoSoBenhAn();
                    break;
                case 4:
                    xoaHoSoBenhAn();
                    break;
                case 0:
                    System.out.println("Quay lại menu chính...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }

    private static void themHoSoBenhAn() {
        System.out.println("\n--- NHẬP HỒ SƠ BỆNH ÁN MỚI ---");

        HoSoBenhAn hs = new HoSoBenhAn();
        hs.Nhap();

        quanLyHSBA.themBenhAn(hs);
    }

    private static void timHoSoBenhAn() {
        System.out.print("Nhập mã hồ sơ cần tìm: ");
        String maHS = scanner.nextLine();

        HoSoBenhAn hs = quanLyHSBA.timkiemBenhAn(maHS);
        if (hs != null) {
            System.out.println(" Tìm thấy hồ sơ:");
            hs.hienThiThongTin();
        } else {
            System.out.println(" Không tìm thấy hồ sơ!");
        }
    }

    private static void xoaHoSoBenhAn() {
        System.out.print("Nhập mã hồ sơ cần xóa: ");
        String maHS = scanner.nextLine();

        quanLyHSBA.xoaBenhAn(maHS);
    }

    // ========== MENU LỊCH HẸN ==========
    private static void menuLichHen() {
        int luaChon;

        do {
            System.out.println("\n--- QUẢN LÝ LỊCH HẸN ---");
            System.out.println("1. Đặt lịch hẹn mới");
            System.out.println("2. Hiển thị tất cả lịch hẹn");
            System.out.println("3. Xác nhận lịch hẹn");
            System.out.println("4. Hủy lịch hẹn");
            System.out.println("5. Xóa lịch hẹn");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            luaChon = scanner.nextInt();
            scanner.nextLine();

            switch (luaChon) {
                case 1:
                    datLichHen();
                    break;
                case 2:
                    quanLyLH.hienThiTatCaLichHen();
                    break;
                case 3:
                    xacNhanLichHen();
                    break;
                case 4:
                    huyLichHen();
                    break;
                case 5:
                    xoaLichHen();
                    break;
                case 0:
                    System.out.println("Quay lại menu chính...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }

    private static void datLichHen() {
        System.out.println("\n--- ĐẶT LỊCH HẸN MỚI ---");

        LichHen lh = new LichHen();
        lh.nhap();


        quanLyLH.themLichHen(lh);
    }

    private static void xacNhanLichHen() {
        System.out.print("Nhập mã lịch hẹn cần xác nhận: ");
        String maLH = scanner.nextLine();

        quanLyLH.xacNhanLichHen(maLH);
    }

    private static void huyLichHen() {
        System.out.print("Nhập mã lịch hẹn cần hủy: ");
        String maLH = scanner.nextLine();

        quanLyLH.huyLichHen(maLH);
    }

    private static void xoaLichHen() {
        System.out.print("Nhập mã lịch hẹn cần xóa: ");
        String maLH = scanner.nextLine();

        quanLyLH.xoaLichHen(maLH);
    }

    // ========== MENU PHÒNG BAN ==========
    private static void menuPhongBan() {
        int luaChon;

        do {
            System.out.println("\n--- QUẢN LÝ PHÒNG BAN ---");
            System.out.println("1. Thêm phòng ban mới");
            System.out.println("2. Hiển thị phòng ban");
            System.out.println("3. Cập nhật ngân sách");
            System.out.println("4. Thêm chi phí");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            luaChon = scanner.nextInt();
            scanner.nextLine();

            switch (luaChon) {
                case 1:
                    themPhongBan();
                    break;
                case 2:
                    hienThiPhongBan();
                    break;
                case 3:
                    capNhatNganSach();
                    break;
                case 4:
                    themChiPhi();
                    break;
                case 0:
                    System.out.println("Quay lại menu chính...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }

    private static void themPhongBan() {
        System.out.println("\n--- THÊM PHÒNG BAN MỚI ---");

        PhongBan pb = new PhongBan();
        pb.nhap(scanner);

        dsPhongBan.add(pb);
        System.out.println(" Đã thêm phòng ban thành công!");
    }

    private static void hienThiPhongBan() {
        if (dsPhongBan.isEmpty()) {
            System.out.println(" Không có phòng ban nào!");
            return;
        }

        System.out.println("\n--- DANH SÁCH PHÒNG BAN ---");
        for (PhongBan pb : dsPhongBan) {
            pb.hienThi();
        }
    }

    private static void capNhatNganSach() {
        System.out.print("Nhập mã phòng ban: ");
        String maPB = scanner.nextLine();

        for (PhongBan pb : dsPhongBan) {
            if (pb.getMaPhongBan().equals(maPB)) {
                System.out.print("Nhập ngân sách mới: ");
                double nganSachMoi = scanner.nextDouble();
                scanner.nextLine();

                pb.setNganSach(nganSachMoi);
                System.out.println(" Đã cập nhật ngân sách!");
                return;
            }
        }

        System.out.println(" Không tìm thấy phòng ban!");
    }

    private static void themChiPhi() {
        System.out.print("Nhập mã phòng ban: ");
        String maPB = scanner.nextLine();

        for (PhongBan pb : dsPhongBan) {
            if (pb.getMaPhongBan().equals(maPB)) {
                System.out.print("Nhập chi phí cần thêm: ");
                double chiPhi = scanner.nextDouble();
                scanner.nextLine();

                pb.themChiPhi(chiPhi);
                return;
            }
        }

        System.out.println(" Không tìm thấy phòng ban!");
    }

    // ========== THỐNG KÊ ==========
    private static void xemThongKe() {
        System.out.println("\n=== THỐNG KÊ TỔNG QUAN ===");
        System.out.println("1. Số lượng bệnh nhân: " + dsBenhNhan.size());
        System.out.println("3. Số lượng phòng ban: " + dsPhongBan.size());


        // Tính tổng tiền từ bệnh nhân
        double tongTien = 0;
        for (BenhNhan bn : dsBenhNhan) {
            tongTien += bn.tinhTien();
        }
        System.out.println("5. Tổng doanh thu từ bệnh nhân: " + tongTien + " VND");

        System.out.println("==========================");
    }
}