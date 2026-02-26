package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;

import ketNoiad.KetNoiGetter;

public class ThongBaoDao {
	public int deleteThongBaoLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from ThongBao where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}

}
