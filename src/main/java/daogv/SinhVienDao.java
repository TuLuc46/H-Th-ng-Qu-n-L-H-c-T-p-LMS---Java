package daogv;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import bean.SinhVien;

public class SinhVienDao {
//	KetNoiGetter con = new KetNoiGetter();
	public SinhVien getDangNhap(String un, String mk) throws Exception {
//			con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select * from SinhVien where idSinhVien=? and MatKhauSV=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, mk);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if (rs.next()) {
			String idSinhVien = rs.getString("idSinhVien");
			String HoTen = rs.getString("HoTen");
			String Email = rs.getString("Email");
			String Khoa = rs.getString("Khoa");
			int NamNhapHoc = rs.getInt("NamNhapHoc");
			Date NgaySinh = rs.getDate("NgaySinh");
			boolean GioiTinh = rs.getBoolean("GioiTinh");
			String MatKhauSV = rs.getString("MatKhauSV");
			sv = new SinhVien(idSinhVien, HoTen, Email, Khoa, NamNhapHoc, NgaySinh, GioiTinh, MatKhauSV, null);
		}
		rs.close();
		return sv;
	}

	public String getAnhDaiDien(String idSinhVien) throws Exception {
		String Anh = "";
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select AnhDaiDien from SinhVien where idSinhVien=? ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		ResultSet rs = cmd.executeQuery();
//		SinhVien sv = null;
		if (rs.next()) {
			Anh = rs.getString(1);
		}
		rs.close();
		return Anh;
	}

	public String getHoTenSinhVien(String idSinhVien) throws Exception {
		String hoTen = "";
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select HoTen from SinhVien where idSinhVien=? ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		ResultSet rs = cmd.executeQuery();
//		SinhVien sv = null;
		if (rs.next()) {
			hoTen = rs.getString(1);
		}
		rs.close();
		return hoTen;
	}
}
