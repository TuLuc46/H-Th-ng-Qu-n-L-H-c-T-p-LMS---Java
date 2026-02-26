package daogv;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

import bean.ThongBao;
import ketNoiad.KetNoiGetter;

public class ThongBaoDao {
//	KetNoiGetter con = new KetNoiGetter();

	public ArrayList<ThongBao> getthongbao(String idGiangVien, String idLopHoc) throws Exception {
		ArrayList<ThongBao> ds = new ArrayList<ThongBao>();
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select*\r\n" + "from Thongbao\r\n" + "where idGiangVien=? and idLopHoc=? order by 1 desc";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1, idGiangVien);
			cmd.setString(2, idLopHoc);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				String idthongBao = rs.getString("idThongBao");
				String Ndthongbap = rs.getString("NoiDungThongBao");
				Date ngaythongbao = rs.getDate("NgayThongBao");
				String TieuDeThongBao = rs.getString("TieuDeThongBao");
				String FileDinhKem = rs.getString("FileDinhKem");
				ThongBao tb = new ThongBao(idthongBao, idLopHoc, idGiangVien, Ndthongbap, ngaythongbao, TieuDeThongBao,
						FileDinhKem);
				ds.add(tb);

			}
			cmd.close();
			rs.close();
		} catch (Exception e) {
		}
		return ds;
	}

	public ArrayList<ThongBao> ctthongbap(String idThongBao) {
		ArrayList<ThongBao> ds = new ArrayList<ThongBao>();
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select *\r\n" + "from ThongBao\r\n" + "where idThongBao=?";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1, idThongBao);
			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				String idLopHoc = rs.getString("idLopHoc");
				String idGiangVien = rs.getString("idGiangVien");
				String Ndthongbap = rs.getString("NoiDungThongBao");
				Date ngaythongbao = rs.getDate("NgayThongBao");
				String TieuDeThongBao = rs.getString("TieuDeThongBao");
				String FileDinhKem = rs.getString("FileDinhKem");
				ThongBao tb = new ThongBao(idThongBao,idLopHoc, idGiangVien , Ndthongbap, ngaythongbao, TieuDeThongBao, FileDinhKem);
				ds.add(tb);
			}
			cmd.close();
			rs.close();
		} catch (Exception e) {
		}
		return ds;
	}

	// them
	public String themID() {
		String idThongBao = null;
		try {
			Connection cn = KetNoiGetter.getInstance().getCn();
			String sqlCount = "DECLARE @maxSo INT;\r\n"
					+ "SELECT @maxSo = MAX(CAST(SUBSTRING(idThongBao, 3, LEN(idThongBao)) AS INT))\r\n"
					+ "FROM ThongBao;\r\n"
					+ "IF @maxSo IS NULL\r\n"
					+ "    SET @maxSo = 0;\r\n"
					+ "DECLARE @newId NVARCHAR(20);\r\n"
					+ "IF @maxSo + 1 < 10000\r\n"
					+ "    SET @newId = 'TB' + RIGHT('0000' + CAST(@maxSo + 1 AS VARCHAR), 4);\r\n"
					+ "ELSE\r\n"
					+ "    SET @newId = 'TB' + CAST(@maxSo + 1 AS VARCHAR);\r\n"
					+ "-- Trả về kết quả\r\n"
					+ "SELECT @newId AS nextId;";
			PreparedStatement cmd = cn.prepareStatement(sqlCount);

			ResultSet rs = cmd.executeQuery();
			if (rs.next()) {
				idThongBao = rs.getString("nextId");
			}
			// tao id

			rs.close();
			cmd.close();
			return idThongBao;
		} catch (Exception e) {
		}
		return idThongBao;

	}
	
	// Lay maxIdThongBao


	public int ThemThongBao(String idThongBao, String file, String TieuDe, String NoiDung, String idLopHoc,
			String idGiangVien) {
		int rss = 0;
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			// them vao csdl
			String sql = "INSERT INTO ThongBao VALUES(?,?,?,?,?,?,?)";
			PreparedStatement cm = cn.prepareStatement(sql);
			LocalDate ngayHienTai = LocalDate.now();

			System.out.println(idThongBao + " " + idLopHoc + " " + idGiangVien + " " + NoiDung + " " + ngayHienTai + " "
					+ TieuDe + " " + file);
			cm.setString(1, idThongBao);
			cm.setString(2, idLopHoc);
			cm.setString(3, idGiangVien);
			cm.setString(4, NoiDung);
			cm.setDate(5, java.sql.Date.valueOf(ngayHienTai));
			cm.setString(6, TieuDe);
			cm.setString(7, file);
			rss = cm.executeUpdate();
			
			cm.close();

		} catch (Exception e) {
		}
		return rss;
	}

	public void XoaTB(String idThongBao) {
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "DELETE FROM Thongbao WHERE idThongBao = ?";
			PreparedStatement ps = cn.prepareStatement(sql);
			ps.setString(1, idThongBao);

			int rowsAffected = ps.executeUpdate();
			if (rowsAffected > 0) {
				System.out.println("Xóa thành công thông báo có ID: " + idThongBao);
			} else {
				System.out.println("Không tìm thấy thông báo để xóa.");
			}
		} catch (Exception e) {
		}
	}
}

