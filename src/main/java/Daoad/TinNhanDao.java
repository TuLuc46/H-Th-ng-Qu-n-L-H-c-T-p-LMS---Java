package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;

import ketNoiad.KetNoiGetter;

public class TinNhanDao {
	public int deleteTinNhanBox(String idBox) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from TinNhan where idBox = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idBox);
		return cmd.executeUpdate();	
	}

}
