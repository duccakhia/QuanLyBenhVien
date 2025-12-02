package quanLy;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class HoSoBenhAn {
    String maHoSo;
    Date ngayTao;
    String chanDoan;
    String diUng;
    String trieuChung;

    public HoSoBenhAn(){
    }

    public HoSoBenhAn(String maHoSo, Date ngayTao,String chanDoan,String diUng,String trieuChung){
        this.chanDoan = chanDoan;
        this.maHoSo = maHoSo;
        this.ngayTao = ngayTao;
        this.diUng = diUng;
        this.trieuChung = trieuChung;
    }

    public String getMaHoSo() {
        return maHoSo;
    }

    public void setMaHoSo(String maHoSo) {
        this.maHoSo = maHoSo;
    }

    public Date getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Date ngayTao) {
        this.ngayTao = ngayTao;
    }

    public String getChanDoan() {
        return chanDoan;
    }

    public void setChanDoan(String chanDoan) {
        this.chanDoan = chanDoan;
    }

    public String getDiUng() {
        return diUng;
    }

    public void setDiUng(String diUng) {
        this.diUng = diUng;
    }

    public String getTrieuChung() {
        return trieuChung;
    }

    public void setTrieuChung(String trieuChung) {
        this.trieuChung = trieuChung;
    }

    public void Nhap(){
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("nhập vào mã hồ sơ ");
        maHoSo = scanner.nextLine();
        System.out.println("nhập ngày tạo hồ sơ(dd/mm/yyyy)");
        try{
            ngayTao = sdf.parse(scanner.nextLine());
        } catch (Exception e){
            System.out.println("nhập ngày không hợp lệ");
        }

        System.out.println("nhập chẩn đoán");
        chanDoan = scanner.nextLine();

        System.out.println("nhập dị ứng");
        diUng = scanner.nextLine();
        System.out.println("nhập triệu chứng bệnh nhân");
        trieuChung = scanner.nextLine();
    }
    public void hienThiThongTin(){
        System.out.println("mã hồ sơ bênh nhân: "+ this.maHoSo);
        System.out.println("ngày tạo hồ sơ: "+ this.ngayTao);
        System.out.println("chẩn đoán: "+ this.chanDoan);
        System.out.println("bênh nhân dị ứng vơi: "+ this.diUng);
        System.out.println("bênh nhân có triệu chứng: "+ this.trieuChung);
    }
}
