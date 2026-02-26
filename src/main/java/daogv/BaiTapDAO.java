package daogv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import bean.BaiTap;

public class BaiTapDAO {
//	KetNoiGetter con = new KetNoiGetter();
	// Lay MAX idBaiTap
	public int getMaxIdBaiTap() {
		int x = 0;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "SELECT CAST(RIGHT((select MAX(idBaiTap) as [maxIdBaiTap] from BaiTap), LEN((select MAX(idBaiTap) as [maxIdBaiTap] from BaiTap)) - 2) AS INT) AS SoThuTu;";
			PreparedStatement sttm = cn.prepareStatement(sql);
			ResultSet rs = sttm.executeQuery();
			if (rs.next()) {
				int idBaiTap = rs.getInt(1);

				x = idBaiTap;
			}
			sttm.close();
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return x;
	}

	//
	public String TaoIdBaiTap() {
		String maxId = null;
		int newId = 1;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String query = "SELECT MAX(IdBaiTap) FROM BaiTap";
			PreparedStatement stmt = cn.prepareStatement(query);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				maxId = rs.getString(1);
			}
			rs.close();
			stmt.close();

			if (maxId != null) {
				String numberPart = maxId.replaceAll("\\D+", "");
				if (!numberPart.isEmpty()) {
					newId = Integer.parseInt(numberPart) + 1;
				}
			}

		} catch (Exception e) {
		}
		return "BT" + String.format("%04d", newId);
	}

	// SapXep Bai Tap
	public List<BaiTap> getListBaiTapByIdLopHocSapXep(String IdLopHoc) {
		List<BaiTap> lstBt = new ArrayList<>();
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select * from BaiTap where idLopHoc = ? ORDER BY CAST(REPLACE(idBaiTap, 'BT', '') AS INT) DESC;";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, IdLopHoc);
			ResultSet rs = sttm.executeQuery();
			while (rs.next()) {
				String idBaiTap = rs.getString(1);
				String idGiangVien = rs.getString(2);
				String TenBT = rs.getString(4);
				Date NgayRaBai = rs.getDate(5);
				Date HanNop = rs.getDate(6);
				String TaiLieuBaiTap = rs.getString(7);
				String NoiDungBaiTap = rs.getString(8);

				BaiTap x = new BaiTap(idBaiTap, idGiangVien, IdLopHoc, TenBT, NgayRaBai, HanNop, TaiLieuBaiTap,
						NoiDungBaiTap);
				lstBt.add(x);
			}
			rs.close();
			sttm.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lstBt;
	}

	// Them bai tap
	public int insertBaiTap(String idBaiTap, String idGv, String idLh, String tenBt, LocalDateTime ngayRaBai,
			LocalDateTime hanNop, String tl, String nd) {
		int kq = 0;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();

			String sql = "insert into BaiTap(idBaiTap, idGiangVien, idLopHoc, TenBT, NgayRaBai, HanNop, TaiLieuBaiTap, NoiDungBaiTap) values(?,?,?,?,?,?,?,?)";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, idBaiTap);
			sttm.setString(2, idGv);
			sttm.setString(3, idLh);
			sttm.setString(4, tenBt);
			sttm.setTimestamp(5, Timestamp.valueOf(ngayRaBai));
			if (hanNop != null) {
				sttm.setTimestamp(6, Timestamp.valueOf(hanNop));
			} else {
				sttm.setNull(6, java.sql.Types.TIMESTAMP);
			}

			sttm.setString(7, tl);
			sttm.setString(8, nd);
			kq = sttm.executeUpdate();

			sttm.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return kq;
	}

	// GetBaiTapById()
	public BaiTap getBaiTapByIdBaiTap(String IdBaiTap) {
		BaiTap x = null;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select * from BaiTap where idBaiTap = ?";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, IdBaiTap);
			ResultSet rs = sttm.executeQuery();
			if (rs.next()) {
				String idGiangVien = rs.getString("idGiangVien");
				String idLopHoc = rs.getString("idLopHoc");
				String TenBT = rs.getString("TenBT");
				Date NgayRaBai = rs.getDate("NgayRaBai");
				Date HanNop = rs.getDate("HanNop");
				String TaiLieuBaiTap = rs.getString("TaiLieuBaiTap");
				String NoiDungBaiTap = rs.getString("NoiDungBaiTap");

				x = new BaiTap(IdBaiTap, idGiangVien, idLopHoc, TenBT, NgayRaBai, HanNop, TaiLieuBaiTap, NoiDungBaiTap);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return x;
	}

	// getListBaiTapByIdLopHoc
	public List<BaiTap> getListBaiTapByIdLopHoc(String IdLopHoc) {
		List<BaiTap> lstBt = new ArrayList<>();
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select * from BaiTap where idLopHoc = ? order by 1 desc";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, IdLopHoc);
			ResultSet rs = sttm.executeQuery();
			while (rs.next()) {
				String idBaiTap = rs.getString(1);
				String idGiangVien = rs.getString(2);
				String TenBT = rs.getString(4);
				Date NgayRaBai = rs.getDate(5);
				Date HanNop = rs.getDate(6);
				String TaiLieuBaiTap = rs.getString(7);
				String NoiDungBaiTap = rs.getString(8);

				BaiTap x = new BaiTap(idBaiTap, idGiangVien, IdLopHoc, TenBT, NgayRaBai, HanNop, TaiLieuBaiTap,
						NoiDungBaiTap);
				lstBt.add(x);
			}
			rs.close();
			sttm.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lstBt;
	}

	//
	public boolean deleteBaiTapById(String idBt) {
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "DELETE FROM BaiTap WHERE idBaiTap = ?";
			PreparedStatement stmt = cn.prepareStatement(sql);

			stmt.setString(1, idBt);
			int daxoa = stmt.executeUpdate();

			return daxoa > 0;
		} catch (Exception e) {
		}
		return false;
	}

}
