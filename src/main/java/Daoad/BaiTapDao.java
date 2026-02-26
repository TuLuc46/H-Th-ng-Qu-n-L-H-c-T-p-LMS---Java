package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.BaiTap;
import ketNoiad.KetNoiGetter;

public class BaiTapDao {
	public int deleteBaiTapLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from BaiTap where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}
	public List<String> getDSidBaiTap(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from BaiTap where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		List<String> ds = new ArrayList<String>();
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String idBaiTap = rs.getString("idBaiTap");
			ds.add(idBaiTap);
		}
		return ds;
	}

}
