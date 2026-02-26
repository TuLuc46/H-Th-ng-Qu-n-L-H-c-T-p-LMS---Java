package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;

import ketNoiad.KetNoiGetter;

public class BaiNopBaiTapDao {
	public int deleteBaiNopBaiTap(String idBT) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from BaiNopBaiTap where idBaiTap = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idBT);
		return cmd.executeUpdate();	
	}

}
