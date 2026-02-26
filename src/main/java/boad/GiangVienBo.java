package boad;

import java.util.List;

import Controllerad.trangChuAdminController;
import Daoad.GiangVienDao;
import bean.GiangVien;

public class GiangVienBo {
	GiangVienDao gvd = new GiangVienDao();
	public GiangVien getDangNhap(String un, String mk) throws Exception{
		return gvd.getDangNhap(un, mk);
	}
	public String getGiangVien(String id) throws Exception{
		return gvd.getGiangVien(id);
	}
	public List<GiangVien> getAll() throws Exception{
		return gvd.getAll();
	}
	public int addGiangVien(String idGiangVien,String HoTen, String Email, String TenTruong,String Khoa,java.sql.Date NgaySinh,boolean GioiTinh, String MatKhauGV) throws Exception{
		return gvd.addGiangVien(idGiangVien, HoTen, Email, TenTruong, Khoa, NgaySinh, GioiTinh, MatKhauGV);
	}

	
	public static void main(String[] args) {
		
		try {
			GiangVienBo gb= new GiangVienBo();
			List<GiangVien> ds = gb.getAll();
			System.out.println(ds.get(1).getHoTen());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
