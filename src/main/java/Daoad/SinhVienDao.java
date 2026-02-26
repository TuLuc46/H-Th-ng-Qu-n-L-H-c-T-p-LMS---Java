package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import bean.SinhVien;
import ketNoiad.KetNoiGetter;

public class SinhVienDao {
	public SinhVien getDangNhap(String un, String mk) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql = "select * from SinhVien where idSinhVien=? and MatKhauSV=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, mk);
		ResultSet rs = cmd.executeQuery();
		SinhVien sv = null;
		if(rs.next()) {
			String idSinhVien = rs.getString("idSinhVien");
			String HoTen = rs.getString("HoTen");
			String Email = rs.getString("Email");
			String Khoa = rs.getString("Khoa");
			int NamNhapHoc = rs.getInt("NamNhapHoc");
			Date NgaySinh = rs.getDate("NgaySinh"); 
			boolean GioiTinh = rs.getBoolean("GioiTinh");
			String MatKhauSV = rs.getString("MatKhauSV");
			String AnhDaiDien = rs.getString("AnhDaiDien");
			sv = new SinhVien(idSinhVien, HoTen, Email, Khoa, NamNhapHoc, NgaySinh, GioiTinh, MatKhauSV, AnhDaiDien);
		}
		rs.close();
	return sv;
}
public int addSinhVien(String idSinhVien,String HoTen, String Email, int NamNhapHoc,String Khoa,java.sql.Date NgaySinh,boolean GioiTinh, String MatKhauSV) throws Exception{
	Connection cn = KetNoiGetter.getInstance().getCn();
	String sql="insert into SinhVien values(?,?,?,?,?,?,?,?,?)";
	PreparedStatement cmd = cn.prepareStatement(sql);
	cmd.setString(1, idSinhVien);
	cmd.setString(2, HoTen);
	cmd.setString(3, Email);
	cmd.setString(4, Khoa);
	cmd.setInt(5, NamNhapHoc);
	cmd.setDate(6, NgaySinh);
	cmd.setBoolean(7, GioiTinh);
	cmd.setString(8, MatKhauSV);
	cmd.setString(9, null);
	return cmd.executeUpdate();
}

}
