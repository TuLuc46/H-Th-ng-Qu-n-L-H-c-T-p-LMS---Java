package daogv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import bean.GiangVien;

public class GiangVienDao {
	KetNoiGetter con = new KetNoiGetter();
	public GiangVien getDangNhap(String un, String mk) throws Exception{
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
//		con.ConnectionDB();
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
			String anh = rs.getString("AnhDaiDien");
			gv = new GiangVien(idGiangVien, HoTen, Email, TenTruong, Khoa, GioiTinh, NgaySinh, MatKhauGV,anh);
		}
		rs.close();
		return gv;
	}
	
	public GiangVien ktrdn(String TenDangNhap,String MatKhau) throws Exception{
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		GiangVien gv=null;
		try {
			String sql="select*\r\n"
					+ "from GiangVien as gv\r\n"
					+ "where gv.MatKhauGV= ? and gv.idGiangVien= ?";
			PreparedStatement cmd= cn.prepareStatement(sql);
			cmd.setString(2,TenDangNhap);
			cmd.setString(1,MatKhau);
			ResultSet rs=cmd.executeQuery();
			System.out.println("chay dc doan ni");
			if(rs.next()) {
				String idGiangVien=rs.getString("idGiangVien");
				String HoTen=rs.getString("HoTen");
				String Email=rs.getString("Email");
				String TenTruong=rs.getString("TenTruong");
				String Khoa=rs.getString("Khoa");
				Date NgaySinh=rs.getDate("NgaySinh");
				boolean GioiTinh=rs.getBoolean("GioiTinh");
				String AnhDaiDien=rs.getString("AnhDaiDien");
				gv = new GiangVien(idGiangVien, HoTen, Email, TenTruong, Khoa, GioiTinh, NgaySinh, MatKhau, AnhDaiDien);
				rs.close();
				
			}
			return gv;
		} catch (Exception e) {
		}
		return gv;
	}
	public String TenGV(String un) throws Exception  {
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String TENGV=null;
		 
		try {
			String sql="select gv.HoTen\r\n"
					+ "from GiangVien as gv\r\n"
					+ "where gv.idGiangVien=?";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1,un);
			ResultSet rs=cmd.executeQuery();
		        if (rs.next()) {
		        	TENGV = rs.getString("HoTen"); // Lấy giá trị Hoten dạng chuỗi
		            rs.close();
		            cmd.close();
		        }
	
		    	return TENGV;
		} catch (Exception e) {
		}
		return TENGV;
	}
	public int doimk(String mkc, String mkm,String idgiangvien) {
		int rs = 0;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
//			con.ConnectionDB();
			String sql="update GiangVien \r\n"
					+ "set MatKhauGV=?\r\n"
					+ "where idGiangVien=? and MatKhauGV=?";
			PreparedStatement cmd= cn.prepareStatement(sql);
			cmd.setString(1,mkm);
			cmd.setString(2,idgiangvien);
			cmd.setString(3, mkc);
			rs=cmd.executeUpdate();

	        cmd.close(); // Đóng PreparedStatement
		} catch (Exception e) {
		}
		return rs;
	}
	public String tenfilecu(String idGiangVien) {
		String tenfilecu=null;
		try {
			con.ConnectionDB();
			String sql="select AnhDaiDien\r\n"
					+ "from GiangVien\r\n"
					+ "where idGiangVien= ?";
			PreparedStatement cmd=con.cn.prepareStatement(sql);
			cmd.setString(1,idGiangVien);
			ResultSet rs=cmd.executeQuery();
			if(rs.next()) {
				tenfilecu=rs.getString("AnhDaiDien");
				rs.close();
	            cmd.close();
			}
			return tenfilecu;
		} catch (Exception e) {
		}
		return tenfilecu;
	}
	public void thaydoi(String namefile,String idGiangVien) {
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql="Update GiangVien\r\n"
					+ "set AnhDaiDien=?\r\n"
					+ "where idGiangVien=? ";
			PreparedStatement cmd= cn.prepareStatement(sql);
			cmd.setString(1, namefile);
			cmd.setString(2, idGiangVien);
			int rs=cmd.executeUpdate();
			if(rs>0) {
				   System.out.println("Luu anh  thành công!");
	        } else {
	            System.out.println("Luu anh Không thành công.");

			}
		} catch (Exception e) {
		}
	}
	
	public String getHoTenGiangVien(String idGiangVien) throws Exception {
		String hoTen = "";
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select HoTen from GiangVien where idGiangVien=? ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idGiangVien);
		ResultSet rs = cmd.executeQuery();
//		GiangVien sv = null;
		if (rs.next()) {
			hoTen= rs.getString(1);
		}
		rs.close();
		return hoTen;
	}
	public String getAnhDaiDienGV(String idGiangVien) throws Exception {
		String Anh = "";
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select AnhDaiDien from GiangVien where idGiangVien=? ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idGiangVien);
		ResultSet rs = cmd.executeQuery();
//		SinhVien sv = null;
		if (rs.next()) {
			Anh= rs.getString(1);
		}
		rs.close();
		return Anh;
	}
}

