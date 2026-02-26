package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import bean.Admin;
import boad.AdminBo;

public class AdminDao {
	public Admin getDangNhap(String un, String mk) throws Exception{
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select * from Admin where idAdmin=? and MatKhau=?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, mk);
		ResultSet rs = cmd.executeQuery();
		Admin ad = null;
		if(rs.next()) {
			String idAdmin = rs.getString("idAdmin");
			String MatKhau = rs.getString("MatKhau");
			ad = new Admin(idAdmin, MatKhau);
		}
		rs.close();
		return ad;
	}
	public static void main(String[] args) {
		try {
			AdminBo ab = new AdminBo();
			Admin ad = ab.getDangNhap("ad123", "123");
			System.out.println(ad.getIdAdmin());
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
}
