package bosv;

import java.util.ArrayList;

import beansv.SinhVien;
import beansv.ThongBao;
import beansv.ViewLichHocSinhVien;
import daosv.SinhVienDao;

public class SinhVienBo {
	SinhVienDao svdao = new SinhVienDao();
	public SinhVien getThongTinSinhVien(String idSinhVien) throws Exception {
		return svdao.getThongTinSinhVien(idSinhVien);
	}
	public ArrayList<ViewLichHocSinhVien> getDanhSachLop(String IDSinhVien){
		return svdao.getDanhSachLop(IDSinhVien);
	}
	public String getDangNhap(String un, String mk) throws Exception{
		return svdao.getDangNhap(un, mk);
	}
	public String getHoTenSinhVien(String idSinhVien) throws Exception {
		return svdao.getHoTenSinhVien(idSinhVien);
	}
	public String getAnhDaiDien(String idSinhVien) throws Exception {
		return svdao.getAnhDaiDien(idSinhVien);
	}

	public ArrayList<ThongBao> getThongBao(String IDSinhVien){
		return svdao.getThongBao(IDSinhVien);
	}
	public boolean updateMatKhauSinhVien(String idSinhVien, String mkmoi) throws Exception {
		return svdao.updateMatKhauSinhVien(idSinhVien, mkmoi);
	}
	public boolean updateAnhDaiDienSinhVien(String idSinhVien, String AnhDaiDien) throws Exception {
		return svdao.updateAnhDaiDienSinhVien(idSinhVien, AnhDaiDien);
	}
}
