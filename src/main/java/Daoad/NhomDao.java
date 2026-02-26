package Daoad;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import bean.LopHoc;
import boad.LopHocBo;
import ketNoiad.KetNoiGetter;

public class NhomDao {
	public int deleteNhomLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from Nhom where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}
	public List<String> getDSidNhom(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from Nhom where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		List<String> ds = new ArrayList<String>();
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String idNhom = rs.getString("idNhom");
			ds.add(idNhom);
		}
		return ds;
	}
	

	
	
}
