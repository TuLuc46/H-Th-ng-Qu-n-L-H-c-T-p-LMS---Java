package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;

import ketNoiad.KetNoiGetter;

public class HocDao {
	public int deleteHocLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from Hoc where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}
	public int addHoc(String idsv, String idlop) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "insert into Hoc values(?,?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idsv);
		cmd.setString(2, idlop);
		return cmd.executeUpdate();	
	}

}
