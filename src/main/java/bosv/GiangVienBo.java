package bosv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import beansv.GiangVien;
import daosv.GiangVienDao;
import daosv.KetNoiGetter;

public class GiangVienBo {
	GiangVienDao gvdao = new GiangVienDao();
	public String getHoTenGiangVien(String idGiangVien) throws Exception {
		return gvdao.getHoTenGiangVien(idGiangVien);
	}
	public String getidGiangVienCuaLop(String idLopHoc) throws Exception {
		return gvdao.getidGiangVienCuaLop(idLopHoc);
	}
	public String getAnhDaiDienGV(String idGiangVien) throws Exception {
		return gvdao.getAnhDaiDienGV(idGiangVien);
	}
	public String getIdGiangVien(String idLopHoc) throws Exception {
		return gvdao.getIdGiangVien(idLopHoc);
	}
	public String getIdGiangVienBaiTap(String idLopHoc) throws Exception {
		return gvdao.getIdGiangVienBaiTap(idLopHoc);
	}
}
