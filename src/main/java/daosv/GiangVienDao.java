package daosv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import beansv.GiangVien;
import beansv.SinhVien;

public class GiangVienDao {
	public String getHoTenGiangVien(String idGiangVien) throws Exception {
		String hoTen = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select HoTen from GiangVien where idGiangVien=? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idGiangVien);
		ResultSet rs = cmd.executeQuery();
		GiangVien sv = null;
		if (rs.next()) {
			hoTen= rs.getString(1);
		}
		rs.close();
		return hoTen;
	}
	public String getAnhDaiDienGV(String idGiangVien) throws Exception {
		String Anh = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select AnhDaiDien from GiangVien where idGiangVien=? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idGiangVien);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if (rs.next()) {
			Anh= rs.getString(1);
		}
		rs.close();
		return Anh;
	}
	public String getidGiangVienCuaLop(String idLopHoc) throws Exception {
		String idGiangVien = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idGiangVien from LopHoc where idLophoc = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		GiangVien sv = null;
		if (rs.next()) {
			idGiangVien= rs.getString(1);
		}
		rs.close();
		return idGiangVien;
	}

	public String getIdGiangVien(String idLopHoc) throws Exception {
		String idGiangVien = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idGiangVien from Thongbao where idLopHoc = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		GiangVien sv = null;
		if (rs.next()) {
			idGiangVien= rs.getString(1);
		}
		rs.close();
		return idGiangVien;
	}
	
	public String getIdGiangVienBaiTap(String idLopHoc) throws Exception {
		String idGiangVien = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idGiangVien from BaiTap where idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		GiangVien sv = null;
		if (rs.next()) {
			idGiangVien= rs.getString(1);
		}
		rs.close();
		return idGiangVien;
	}
}
