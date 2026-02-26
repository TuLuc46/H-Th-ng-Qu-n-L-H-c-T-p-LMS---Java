package Daoad;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.LopHoc;
import ketNoiad.KetNoiGetter;

public class LopHocDao {
	
	public List<LopHoc> getAll() throws Exception{
		List<LopHoc> ds = new ArrayList<LopHoc>();
		Connection kn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from LopHoc";
		PreparedStatement cmd = kn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idLopHoc = rs.getString("idLopHoc");
			 String TenLopHoc = rs.getString("TenLopHoc");
			 String idGiangVien = rs.getString("idGiangVien");
			 String LichHoc = rs.getString("LichHoc");
			 Date NgayTao = rs.getDate("NgayTao");
			 Date NgayKetThuc = rs.getDate("NgayKetThuc");
			 ds.add(new LopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayTao, NgayKetThuc));
		}
		rs.close();
		return ds;
	}
	
	public int getSoLuongSinhVien(String id) throws Exception{
		Connection kn = KetNoiGetter.getInstance().getCn();
		String sql  = "select  lh.idLopHoc, isnull(count(idSinhVien),0) as SoLuongSinhVien from Hoc as h right Join LopHoc as lh ON h.idLopHoc = lh.idLopHoc\r\n"
				+ "where lh.idLopHoc = ? \r\n"
				+ "group by lh.idLopHoc\r\n";

		PreparedStatement cmd = kn.prepareStatement(sql);
		cmd.setString(1, id);
		ResultSet rs = cmd.executeQuery();
		int sl =0;
		while(rs.next()) {
			 sl = rs.getInt("SoLuongSinhVien");
		}
		rs.close();
		return sl;
	}
	
	public List<LopHoc> TimKiemDaDuyet(String key) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		List<LopHoc> ds= new ArrayList<LopHoc>();
		String sql  = "select LopHoc.* from LopHoc LEFT JOIN GiangVien as gv ON gv.idGiangVien = LopHoc.idGiangVien\r\n"
				+ "where NgayTao is not null and idLopHoc like ? or NgayTao is not null and  TenLopHoc like ? or NgayTao is not null and LopHoc.idGiangVien like ? or NgayTao is not null and gv.HoTen like ? \r\n"
				+ " ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, "%"+key.toLowerCase()+"%" );
		cmd.setString(2, "%"+key.toLowerCase()+"%" );
		cmd.setString(3, "%"+key.toLowerCase()+"%" );
		cmd.setString(4, "%"+key.toLowerCase()+"%" );
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idLopHoc = rs.getString("idLopHoc");
			 String TenLopHoc = rs.getString("TenLopHoc");
			 String idGiangVien = rs.getString("idGiangVien");
			 String LichHoc = rs.getString("LichHoc");
			 Date NgayTao = rs.getDate("NgayTao");
			 Date NgayKetThuc = rs.getDate("NgayKetThuc");
			 ds.add(new LopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayTao, NgayKetThuc));
		}
		rs.close();
		return ds;
	}
	
	public List<LopHoc> TimKiemChuaDuyet(String key) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		List<LopHoc> ds= new ArrayList<LopHoc>();
		String sql  = "select LopHoc.* from LopHoc LEFT JOIN GiangVien as gv ON gv.idGiangVien = LopHoc.idGiangVien\r\n"
				+ "where NgayTao is null and idLopHoc like ? or NgayTao is null and  TenLopHoc like ? or NgayTao is null and LopHoc.idGiangVien like ? or NgayTao is null and gv.HoTen like ? \r\n"
				+ " ";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, "%"+key.toLowerCase()+"%" );
		cmd.setString(2, "%"+key.toLowerCase()+"%" );
		cmd.setString(3, "%"+key.toLowerCase()+"%" );
		cmd.setString(4, "%"+key.toLowerCase()+"%" );
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idLopHoc = rs.getString("idLopHoc");
			 String TenLopHoc = rs.getString("TenLopHoc");
			 String idGiangVien = rs.getString("idGiangVien");
			 String LichHoc = rs.getString("LichHoc");
			 Date NgayTao = rs.getDate("NgayTao");
			 Date NgayKetThuc = rs.getDate("NgayKetThuc");
			 ds.add(new LopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayTao, NgayKetThuc));
		}
		rs.close();
		return ds;
	}
	
	public boolean kiemTraID(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "select idLopHoc from LopHoc where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		ResultSet rs = cmd.executeQuery(sql);
		if(rs.next()) {
			return true;
		}
		return false;		
	}
	
	public int deleteLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from LopHoc where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}
	
	public int updateLopHoc(String ml, String tl, String idGV, String lh, Date NgayKetThuc) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "update LopHoc set TenLopHoc=?,idGiangVien=?,LichHoc=?,NgayKetThuc=? where idLopHoc=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, tl);
		cmd.setString(2, idGV);
		cmd.setString(3, lh);
		cmd.setDate(4, NgayKetThuc);
		cmd.setString(5, ml);
		return cmd.executeUpdate();
	}
	
	public List<LopHoc> getDSDaDuyet() throws Exception{
		List<LopHoc> ds = new ArrayList<LopHoc>();
		Connection kn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from LopHoc where NgayTao is not null";
		PreparedStatement cmd = kn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idLopHoc = rs.getString("idLopHoc");
			 String TenLopHoc = rs.getString("TenLopHoc");
			 String idGiangVien = rs.getString("idGiangVien");
			 String LichHoc = rs.getString("LichHoc");
			 Date NgayTao = rs.getDate("NgayTao");
			 Date NgayKetThuc = rs.getDate("NgayKetThuc");
			 ds.add(new LopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayTao, NgayKetThuc));
		}
		rs.close();
		return ds;
	} 
	
	public List<LopHoc> getDSChuaDuyet() throws Exception{
		List<LopHoc> ds = new ArrayList<LopHoc>();
		Connection kn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from LopHoc where NgayTao is null";
		PreparedStatement cmd = kn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			 String idLopHoc = rs.getString("idLopHoc");
			 String TenLopHoc = rs.getString("TenLopHoc");
			 String idGiangVien = rs.getString("idGiangVien");
			 String LichHoc = rs.getString("LichHoc");
			 Date NgayTao = rs.getDate("NgayTao");
			 Date NgayKetThuc = rs.getDate("NgayKetThuc");
			 ds.add(new LopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayTao, NgayKetThuc));
		}
		rs.close();
		return ds;
	} 
	
	public int DuyetLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "update LopHoc set NgayTao =? where idLopHoc=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setDate(1, Date.valueOf(LocalDate.now()));
		cmd.setString(2, ml);
		return cmd.executeUpdate();
	}
	
	public int addLopHoc(String idLopHoc, String TenLopHoc, String idGiangVien, String LichHoc, Date NgayKetThuc) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql="insert into LopHoc values(?,?,?,?,?,?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, TenLopHoc);
		cmd.setString(3, idGiangVien);
		cmd.setString(4, LichHoc);
		cmd.setDate(5, null);
		cmd.setDate(6, NgayKetThuc);
		return cmd.executeUpdate();
	}
	
	public int HuyDuyetLopHoc(String idLopHoc) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "update LopHoc set NgayTao= NULL where idLopHoc=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		return cmd.executeUpdate();
	}
	
	public static void main(String[] args) {
		LopHocDao l = new LopHocDao();
		try {
			System.out.println(l.HuyDuyetLopHoc("Test2"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
