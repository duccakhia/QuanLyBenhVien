package quanLy;

import java.util.ArrayList;
import java.util.Iterator;
public class IquanLyHoSoBenhAn implements IHoSoBenhAn {
    private ArrayList<HoSoBenhAn> danhSachHoSo;

    public IquanLyHoSoBenhAn (){
        this.danhSachHoSo = new ArrayList<>();
    }

    @Override
    public void themBenhAn(HoSoBenhAn hoSo) {
        danhSachHoSo.add(hoSo);
        System.out.println("Thêm hồ sơ thành công!");
    }
    @Override
    public void xoaBenhAn(String maHoSo) {
        boolean found = false;
        Iterator<HoSoBenhAn> iterator = danhSachHoSo.iterator(); //iterator tro đầu danh sách

        while (iterator.hasNext()) {
            HoSoBenhAn hoSo = iterator.next();
            if (hoSo.getMaHoSo().equals(maHoSo)) {
                iterator.remove();
                found = true;
                System.out.println("Xóa hồ sơ thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy hồ sơ với mã: " + maHoSo);
        }
    }

    @Override
    public void capNhatBenhAn(String maHoSo, HoSoBenhAn hoSoMoi) {
        boolean found = false;
        for (int i = 0 ; i < danhSachHoSo.size(); i++){
            HoSoBenhAn hoSo = danhSachHoSo.get(i);  // lưu lại i danh sách
            if(hoSo.getMaHoSo().equals(maHoSo)){
                danhSachHoSo.set(i,hoSoMoi);
                found = true;
                System.out.println("cập nhật thành công");
               break;
            }
            if(!found){
                System.out.println("không tim thấy hồ sơ"+maHoSo);
            }
        }
    }

    @Override
    public HoSoBenhAn timkiemBenhAn(String maHoSo) {
        for(HoSoBenhAn hoSO :danhSachHoSo){
            if(hoSO.getMaHoSo().equals(maHoSo)){
                return hoSO;
            }
        }
        return null;
    }

    @Override
    public void hienThiTatCa() {
          if(danhSachHoSo.isEmpty()){
              System.out.println("danh sách rỗng");
          }
          else{
              System.out.println("danh sách hồ sơ bệnh án");
              for (HoSoBenhAn hoSo : danhSachHoSo){
                  hoSo.hienThiThongTin();
              }
          }
    }

}
