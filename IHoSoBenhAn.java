package quanLy;

public interface IHoSoBenhAn {
    void themBenhAn(HoSoBenhAn hoSo);
    void xoaBenhAn(String maHoSo);
    void capNhatBenhAn(String maHoSo, HoSoBenhAn hoSoMoi);
    HoSoBenhAn timkiemBenhAn(String maHoSo);
    void hienThiTatCa();
}