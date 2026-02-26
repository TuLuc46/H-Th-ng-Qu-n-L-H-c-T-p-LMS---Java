package Daoad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import ketNoiad.KetNoiGetter;

public class BoxChatDao {
	public int deleteBoxChatLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "delete from BoxChat where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		return cmd.executeUpdate();	
	}
	public String getIdBoxLopHoc(String ml) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from BoxChat where idLopHoc = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, ml);
		String idBox = null;
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			idBox = rs.getString("idBox");
		}
		return idBox;
	}
	
	public List<String> getDSidBoxChatNhom(String idnhom) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "select * from BoxChat where idNhom = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idnhom);
		List<String> ds = new ArrayList<String>();
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String idBox = rs.getString("idBox");
			ds.add(idBox);
		}
		return ds;
	}
	
	public int addBoxChat(String idBox,String idLopHoc, String TenBox, String idNhom, Boolean gvNT) throws Exception{
		Connection cn = KetNoiGetter.getInstance().getCn();
		String sql  = "insert into BoxChat values(?,?,?,?,?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idBox);
		cmd.setString(2, idLopHoc);
		cmd.setString(3, TenBox);
		cmd.setString(4, idNhom);
		cmd.setBoolean(5, gvNT);
		return cmd.executeUpdate();
	}
	public String TaoIdBox() throws Exception {
		String maxId = null;
		Connection cn = KetNoiGetter. getInstance() .getCn();
		String query = "SELECT MAX (idBox) FROM BoxChat";
		PreparedStatement stmt = cn.prepareStatement ( query) ;
		ResultSet rs = stmt. executeQuery () ;
		if (rs.next ()) {
			maxId = rs.getString (1) ;
		}
		rs.close () ;
		stmt.close ();
		int newId = 1;
		if (maxId != null) {
			String numberPart = maxId. replaceAll ("\\D+", "") ;
			if (!numberPart.isEmpty ()) {
				newId = Integer . parseInt (numberPart) + 1;
			}
		}
		return "BOX" + String . format ("$03d", newId) ;
	}

}
