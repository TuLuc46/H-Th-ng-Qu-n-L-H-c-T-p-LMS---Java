package daosv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import beansv.SinhVien;
import beansv.ThongBao;
import beansv.ViewLichHocSinhVien;

public class SinhVienDao {
	public SinhVien getThongTinSinhVien(String idSinhVien) throws Exception {
		SinhVien sv = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from SinhVien where idSinhVien=?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			String IdSinhVien = rs.getString(1);
			String HoTen = rs.getString(2);
			String Email = rs.getString(3);
			String Khoa = rs.getString(4);
			int NamNhapHoc = rs.getInt(5);
			Date NgaySinh = rs.getDate(6);
			boolean GioiTinh = rs.getBoolean(7);
			String AnhDaiDien = rs.getString(9);
			sv = new SinhVien(IdSinhVien, HoTen, Email, Khoa, NamNhapHoc, NgaySinh, GioiTinh, null, AnhDaiDien);
		}
		rs.close();
		return sv;
	}
	public ArrayList<ViewLichHocSinhVien> getDanhSachLop(String IDSinhVien){
		var lst = new ArrayList();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		try {
			PreparedStatement stmt = cnn.prepareStatement("select * from View_LopHocSinhVien where idSinhVien = ? and NgayTao IS NOT NULL");
			stmt.setString(1, IDSinhVien);
			ResultSet rs = stmt.executeQuery();
			while(rs.next()) {
				String idSinhVien = rs.getString(1);
				String idLopHoc = rs.getString(2);
				String TenLopHoc = rs.getString(3);
				String LichHoc =  rs.getString(4);
				Date ngayTao = rs.getDate(5);
				ViewLichHocSinhVien sv = new ViewLichHocSinhVien(idSinhVien, idLopHoc, TenLopHoc, LichHoc, ngayTao);
				lst.add(sv);
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lst;
	}
	public String getDangNhap(String un, String mk) throws Exception {
		String kq = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from SinhVien where idSinhVien=? and MatKhauSV=?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, mk);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if (rs.next()) {
			kq = un;
		}
		rs.close();
		return kq;
	}
	public String getHoTenSinhVien(String idSinhVien) throws Exception {
		String hoTen = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select HoTen from SinhVien where idSinhVien=? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if (rs.next()) {
			hoTen= rs.getString(1);
		}
		rs.close();
		return hoTen;
	}
	public String getAnhDaiDien(String idSinhVien) throws Exception {
		String Anh = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select AnhDaiDien from SinhVien where idSinhVien=? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if (rs.next()) {
			Anh= rs.getString(1);
		}
		rs.close();
		return Anh;
	}

	public ArrayList<ThongBao> getThongBao(String IDLopHoc){
		var lst = new ArrayList();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		try {
			PreparedStatement stmt = cnn.prepareStatement("select * from ThongBao where idLopHoc = ?");
			stmt.setString(1, IDLopHoc);
			ResultSet rs = stmt.executeQuery();
			while(rs.next()) {
				String idThongBao = rs.getString(1);
				String idLopHoc = rs.getString(2);
				String idGiangVien = rs.getString(3);
				String NoiDungThongBao =  rs.getString(4);
				Date NgayThongBao = rs.getDate(5);
				String TieuDeThongBao = rs.getString(6);
				String FileDinhKem = rs.getString(7);
				ThongBao tb = new ThongBao(idThongBao, idLopHoc, idGiangVien, NoiDungThongBao, NgayThongBao, TieuDeThongBao, FileDinhKem);
				lst.add(tb);
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lst;
	}
	public boolean updateMatKhauSinhVien(String idSinhVien, String mkmoi) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE SinhVien SET MatKhauSV = ? WHERE idSinhVien = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, mkmoi);
		cmd.setString(2, idSinhVien);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
		
	}
	public boolean updateAnhDaiDienSinhVien(String idSinhVien, String AnhDaiDien) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE SinhVien SET AnhDaiDien = ? WHERE idSinhVien = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, AnhDaiDien);
		cmd.setString(2, idSinhVien);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
		
	}
}
