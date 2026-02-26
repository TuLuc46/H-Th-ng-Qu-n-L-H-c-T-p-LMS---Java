package daogv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import bean.DsSvNopBt;

public class DsNopBaiTapDAO {
//	KetNoiGetter con = new KetNoiGetter();
	// getSinhVienNopBaiTapByidBaiTapand
	public List<DsSvNopBt> getSinhVienNopBaiTapByidBaiTap(String idBaiTap, String idLopHoc){
		List<DsSvNopBt> lst = new ArrayList<>();
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
//			con.ConnectionDB();
			String sql = "SELECT \r\n"
					+ "    DISTINCT sv.idSinhVien, \r\n"
					+ "    sv.HoTen, \r\n"
					+ "    nbt.NgayNopBai,\r\n"
					+ "    nbt.fileNopBai,\r\n"
					+ "    CASE\r\n"
					+ "        WHEN nbt.idSinhVien IS NOT NULL THEN 1\r\n"
					+ "        ELSE 0\r\n"
					+ "    END AS trangThai\r\n"
					+ "FROM SinhVien AS sv \r\n"
					+ "JOIN Hoc AS h ON sv.idSinhVien = h.idSinhVien\r\n"
					+ "JOIN LopHoc AS l ON h.idLopHoc = l.idLopHoc\r\n"
					+ "JOIN BaiTap AS bt ON l.idLopHoc = bt.idLopHoc\r\n"
					+ "LEFT JOIN BaiNopBaiTap AS nbt \r\n"
					+ "    ON sv.idSinhVien = nbt.idSinhVien AND bt.idBaiTap = nbt.idBaiTap\r\n"
					+ "WHERE l.idLopHoc = ? AND bt.idBaiTap = ? order by nbt.NgayNopBai desc";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, idLopHoc);
			sttm.setString(2, idBaiTap);
			ResultSet rs = sttm.executeQuery();
			while(rs.next()) {
				String idSinhVien = rs.getString(1);
				String hoTen = rs.getString(2);
				Date ngayNop = rs.getDate(3);
				String fileNopBai = rs.getString(4);
				Boolean trangThai = rs.getBoolean(5);
				
				DsSvNopBt x = new DsSvNopBt(idSinhVien, hoTen, ngayNop,trangThai,fileNopBai);
				lst.add(x);
			}
			sttm.close(); rs.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return lst;
	}
	
}
