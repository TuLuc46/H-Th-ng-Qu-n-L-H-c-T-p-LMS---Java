package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import bean.GiangVien;
import ketNoiad.KetNoiGetter;

public class GiangVienDao {
	public GiangVien getDangNhap(String un, String mk) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql = "select * from GiangVien where idGiangVien=? and MatKhauGV=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, mk);
		ResultSet rs = cmd.executeQuery();
		GiangVien gv = null;
		if(rs.next()) {
			String idGiangVien = rs.getString("idGiangVien");
			String HoTen = rs.getString("HoTen");
			String Email = rs.getString("Email");
			String TenTruong = rs.getString("TenTruong");
			String Khoa = rs.getString("Khoa");
			Date NgaySinh = rs.getDate("NgaySinh"); 
			boolean GioiTinh = rs.getBoolean("GioiTinh");
			String MatKhauGV = rs.getString("MatKhauGV");
			String AnhDaiDien = rs.getString("AnhDaiDien");
			gv = new GiangVien(idGiangVien, HoTen, Email, TenTruong, Khoa, GioiTinh, NgaySinh, MatKhauGV, AnhDaiDien);
		}
		rs.close();
		return gv;
	}
	public String getGiangVien(String id) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql = "select * from GiangVien where idGiangVien=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, id);
		ResultSet rs = cmd.executeQuery();
		String ht = null;
		if(rs.next())
			ht = rs.getString("HoTen");
		return ht;
	}
	public List<GiangVien> getAll() throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		List<GiangVien> ds = new ArrayList<GiangVien>();
		String sql= "select * from GiangVien";
		PreparedStatement cmd = cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idGiangVien = rs.getString("idGiangVien");
			 String HoTen = rs.getString("HoTen");
			 String Email = rs.getString("Email");
			 String TenTruong = rs.getString("TenTruong");
			 String Khoa = rs.getString("Khoa");
			 boolean GioiTinh = rs.getBoolean("GioiTinh"); 
			 Date NgaySinh = rs.getDate("NgaySinh");
			 String MatKhauGV = rs.getString("MatKhauGV");
			 String AnhDaiDien =rs.getString("AnhDaiDien");
			ds.add(new GiangVien(idGiangVien, HoTen, Email, TenTruong, Khoa, GioiTinh, NgaySinh, MatKhauGV, AnhDaiDien));
		}
		rs.close();
		return ds;
	}
	public int addGiangVien(String idGiangVien,String HoTen, String Email, String TenTruong,String Khoa,java.sql.Date NgaySinh,boolean GioiTinh, String MatKhauGV) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql="insert into GiangVien values(?,?,?,?,?,?,?,?,?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idGiangVien);
		cmd.setString(2, HoTen);
		cmd.setString(3, Email);
		cmd.setString(4, TenTruong);
		cmd.setString(5, Khoa);
		cmd.setDate(6, NgaySinh);
		cmd.setBoolean(7, GioiTinh);
		cmd.setString(8, MatKhauGV);
		cmd.setString(9, null);
		return cmd.executeUpdate();
	}
	public static void main(String[] args) {
		try {
			GiangVienDao d = new GiangVienDao();
			System.out.println(d.getGiangVien("GV001"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
