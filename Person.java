package quanLy;

import java.util.Date;
import java.util.Scanner;

public class Person {
    private String PersonID;
    private String hoTen;
    private String ngaySinh;
    private String gioiTinh;
    private String diaChi;
    private String soDienThoai;
    private Scanner scanner = new Scanner(System.in);


   public Person(){

    }

    public Person(String personID, String hoTen, String ngaySinh, String gioiTinh, String diaChi, String soDienThoai) {
        this.PersonID = personID;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
    }


    //getter and setter
    public void setPersonID(String personID){
       this.PersonID = PersonID;
    }
    public String getPersonID(){
       return PersonID;
    }

    public void sethoTen(String hoTen){
       this.hoTen = hoTen;
    }

    public String getHoTen(){
       return hoTen;
    }

    public void setNgaySinh(String ngaySinh){
       this.ngaySinh = ngaySinh;
    }

    public String getNgaySinh(){
       return ngaySinh;
    }

    public void setGioiTinh(String gioiTinh){
       this.gioiTinh = gioiTinh;
    }

    public String getGioiTinh(){
       return gioiTinh;
    }

    public String getDiaChi(){
       return diaChi;
    }

    public void setDiaChi(String diaChi){
       this.diaChi = diaChi;
    }

    public String getSoDienThoai(){
       return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai){
       this.soDienThoai = soDienThoai;
    }
    public void Nhap(){
        System.out.println("nhap perSonID");
        this.PersonID = this.scanner.nextLine();
        System.out.println("nhập vào họ tên");
        this.hoTen = this.scanner.nextLine();
        System.out.println("nhập vào họ tên");
        this.ngaySinh = this.scanner.nextLine();
        System.out.println("nhâp vào giới tính ");
        this.gioiTinh = this.scanner.nextLine();
        System.out.println("nhập vào địa chỉ");
        this.diaChi = this.scanner.nextLine();
        System.out.println("nhâp vào số điện thoại");
        this.soDienThoai = this.scanner.nextLine();
    }
}
