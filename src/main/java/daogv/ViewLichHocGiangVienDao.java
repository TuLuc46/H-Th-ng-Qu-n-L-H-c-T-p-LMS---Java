package daogv;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import bean.ViewLichHocGiangVien;

public class ViewLichHocGiangVienDao {
//	KetNoiGetter con = new KetNoiGetter();
	public ArrayList<ViewLichHocGiangVien> getDanhSachLop(String idGiangVien1) {
		var lst = new ArrayList<ViewLichHocGiangVien>();
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			PreparedStatement cmd = cn
					.prepareStatement("select*\r\n" + "from View_LopHocGiangVien\r\n" + "where idGiangVien= ?  ");
			cmd.setString(1, idGiangVien1);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				String idGiangVien = rs.getString("idGiangVien");
				String idLopHoc = rs.getString("idLopHoc");
				String TenLopHoc = rs.getString("TenLopHoc");
				String LichHoc = rs.getString("LichHoc");
				ViewLichHocGiangVien sv = new ViewLichHocGiangVien(idGiangVien, idLopHoc, TenLopHoc, LichHoc);
				lst.add(sv);
			}
			rs.close();
			cmd.close();
		} catch (Exception e) {
		}
		return lst;
	}
}
