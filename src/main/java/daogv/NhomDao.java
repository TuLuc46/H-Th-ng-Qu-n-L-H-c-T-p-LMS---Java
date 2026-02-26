package daogv;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Nhom;

public class NhomDao {
//	KetNoiGetter con = new KetNoiGetter();
	// Lay ds nhom cua lop hoc dang truy cap da duyet
	List<Nhom> lstNhom = new ArrayList<>();

	public List<Nhom> getListNhomByIdLop(String IdLop) {
		try {
			// Connection cnn = KetNoiGetter.getInstance().getCnn();
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			/*
			 * if (con == null) { System.out.println("Connection is null!"); } else {
			 * System.out.println("Connection established successfully."); }
			 */
			String sql = "select * from Nhom where idLopHoc = ?";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, IdLop);
			ResultSet rs = sttm.executeQuery();
			while (rs.next()) {
				String idNhom = rs.getString("idNhom");
				String idLopHoc = rs.getString("idLopHoc");
				String NhiemVu = rs.getString("NhiemVu");
				String TenNhom = rs.getString("TenNhom");
				Boolean trangThai = rs.getBoolean("TrangThai");
				Nhom x = new Nhom(idNhom, idLopHoc, NhiemVu, TenNhom, trangThai);
				lstNhom.add(x);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lstNhom;
	}

	// Lay so luong thanh vien trong nhom do
	public int getNumberSinhVienByIdNhom(String idNhom) {
		int kq = 0;
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			/*
			 * if (con == null) { System.out.println("Connection is null!"); } else {
			 * System.out.println("Connection established successfully."); }
			 */
			String sql = "select count(h.idSinhVien) as Sl from  Hoc as h \r\n"
					+ "join Nhom as n on h.idLopHoc = n.idLopHoc and h.idNhom = n.idNhom\r\n" + "where  n.idNhom = ?";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, idNhom);
			ResultSet rs = sttm.executeQuery();
			if (rs.next())
				kq = rs.getInt(1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return kq;
	}

	// Xóa nhóm theo idNhom
	public int deleteNhomByIdNhom(String idNhom) throws ClassNotFoundException {
		int kq = 0;
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			CallableStatement callableStatement = null;
			String sql = "{CALL XoaNhom(?)}"; // Thủ tục đã tạo trong SQL Server
			callableStatement = cn.prepareCall(sql);
			callableStatement.setString(1, idNhom);
			kq = callableStatement.executeUpdate();

			callableStatement.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return kq;
	}

	// Cập nhật trạng thái nhóm idNhom
	public int updateTrangThaiNhomByIdNhom(String idNhom) {
		int kq = 0;
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "Update Nhom\r\n" + "	set TrangThai = 1\r\n" + "	where idNhom = ?"; // Thủ tục đã tạo trong
																								// SQL Server
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, idNhom);
			kq = sttm.executeUpdate();

			sttm.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return kq;
	}
}
