package daogv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.ViewTinNhan;

public class ViewTinNhanDAO {
//	KetNoiGetter con = new KetNoiGetter();
	//Lấy NoiDungTinNhan với giảng viên từ bảng ViewTinNhan thông qua isGVNT = True
		public List<ViewTinNhan> getMessagesGVNT(){
			List<ViewTinNhan> messages = new ArrayList<>();
			try {
//				con.ConnectionDB();
				Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
				String sql = "select * from View_TinNhanGV where isGVNT = 1 and idNhom is NULL";
				PreparedStatement cmd = cn.prepareStatement(sql);
				ResultSet rs = cmd.executeQuery();
				while(rs.next()) {
					String idTinNhan = rs.getString("idTinNhan");
					String idNguoiGui = rs.getString("idNguoiGui");
					String NoiDungTinNhan = rs.getString("NoiDungTinNhan");
					String fileDinhKem = rs.getString("fileDinhKem");
					String idBox = rs.getString("idBox");
					String idNhom = rs.getString("idNhom");
					String idLopHoc = rs.getString("idLopHoc");
					boolean isGVNT = rs.getBoolean("isGVNT");
					String HoTenSV = rs.getString("HoTen");
					String HoTenGV = rs.getString("Expr1");
					
					ViewTinNhan tn = new ViewTinNhan(idLopHoc, idNhom, idBox, idTinNhan, idNguoiGui, NoiDungTinNhan, fileDinhKem,HoTenSV, isGVNT, HoTenGV);
					messages.add(tn);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return messages;
		}
}
