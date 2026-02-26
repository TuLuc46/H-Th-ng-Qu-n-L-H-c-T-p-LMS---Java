package daogv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import bean.LopHoc;
import bean.SinhVien;
import bean.ViewTinNhan;
import bogv.GiangVienBo;
import bogv.SinhVienBo;

public class LopHocDAO {
	// getLopHocByIdGiangVien
//	KetNoiGetter con = new KetNoiGetter();
	public ArrayList<SinhVien> DanhSachSapXep(String idLopHoc) throws Exception {
		ArrayList<SinhVien> ds = new ArrayList<SinhVien>();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		try {

			String sql = "select  sv.idSinhVien,sv.HoTen from Hoc as h\r\n"
					+ "					join SinhVien as sv on sv.idSinhVien=h.idSinhVien\r\n"
					+ "					join LopHoc as lh on lh.idLopHoc=h.idLopHoc\r\n"
					+ "					join GiangVien as gv on gv.idGiangVien=lh.idGiangVien\r\n"
					+ "where lh.idLopHoc= ?"
					+ "order by RIGHT(ltrim(rtrim(sv.HoTen)), CHARINDEX(' ', REVERSE(ltrim(rtrim(sv.HoTen))) + ' ') - 1)";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1, idLopHoc);
			ResultSet rs = cmd.executeQuery();

			while (rs.next()) {
				String idSinhVien = rs.getString("idSinhVien"); // Lấy ID sinh viên
				String hoTen = rs.getString("HoTen");
				SinhVien v = new SinhVien(idSinhVien, hoTen);
				ds.add(v);

			}
			rs.close();
			cmd.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return ds;
	}
	
	public List<LopHoc> getLopHocByIdGiangVien(String IdGiangVien) {
		List<LopHoc> lstLH = new ArrayList<>();
		try {
//			con.ConnectionDB();
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select * from LopHoc where idGiangVien = ? and NgayTao is not null";
			PreparedStatement sttm = cn.prepareStatement(sql);
			sttm.setString(1, IdGiangVien);
			ResultSet rs = sttm.executeQuery();
			while (rs.next()) {
				String idLopHoc = rs.getString("idLopHoc");
				String TenLopHoc = rs.getString("TenLopHoc");
				String idGiangVien = rs.getString("idGiangVien");
				String lichHoc = rs.getString("LichHoc");
				Date NgayTao = rs.getDate("NgayTao");
				Date NgayKetThuc = rs.getDate("NgayKetThuc");
				LopHoc x = new LopHoc(idLopHoc, TenLopHoc, idGiangVien, lichHoc, NgayTao, NgayKetThuc);
				lstLH.add(x);
			}
			rs.close();
			sttm.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lstLH;
	}

	public ArrayList<SinhVien> DanhSach(String idLopHoc) throws Exception {
		ArrayList<SinhVien> ds = new ArrayList<SinhVien>();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		try {
			String sql = "select  sv.idSinhVien,sv.HoTen from Hoc as h\r\n"
					+ "					join SinhVien as sv on sv.idSinhVien=h.idSinhVien\r\n"
					+ "					join LopHoc as lh on lh.idLopHoc=h.idLopHoc\r\n"
					+ "					join GiangVien as gv on gv.idGiangVien=lh.idGiangVien\r\n"
					+ "where lh.idLopHoc= ?";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1, idLopHoc);
			ResultSet rs = cmd.executeQuery();

			while (rs.next()) {
				String idSinhVien = rs.getString("idSinhVien"); // Lấy ID sinh viên
				String hoTen = rs.getString("HoTen");
				SinhVien v = new SinhVien(idSinhVien, hoTen);
				ds.add(v);

			}
			rs.close();
			cmd.close();
		} catch (Exception e) {
		}
		return ds;
	}

	public String TimNhom(String idSinhVien, String idLh) {

		String tenNhom = null;
		try {
			Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
			String sql = "select n.TenNhom\r\n" + "from Hoc as h \r\n" + "join Nhom as n on n.idNhom=h.idNhom\r\n"
					+ "join SinhVien as sv on sv.idSinhVien=h.idSinhVien\r\n"
					+ "where sv.idSinhVien=? and h.idLopHoc=?";
			PreparedStatement cmd = cn.prepareStatement(sql);
			cmd.setString(1, idSinhVien);
			cmd.setString(2, idLh);
			ResultSet rs = cmd.executeQuery();
			while (rs.next()) {
				tenNhom = rs.getString("TenNhom");
			}
			rs.close();
			cmd.close();
		} catch (Exception e) {
		}
		return tenNhom;
	}

	public String getIdBoxGVNT(String idLopHoc) throws Exception {
		String idbox = "";
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select idBox from BoxChat where idLopHoc = ? and isGVNT = N'true'";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idbox = rs.getString(1);
		}
		rs.close();
		return idbox;
	}

	public ArrayList<ViewTinNhan> getMessagesGVNT(String IdBox) throws Exception {
		ArrayList<ViewTinNhan> messages = new ArrayList<>();
		GiangVienBo gvbo = new GiangVienBo();
		SinhVienBo svbo = new SinhVienBo();
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select * from View_TinNhan where isGVNT = N'True' and idBox = ? order by 1 desc";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, IdBox);
		ResultSet rs = cmd.executeQuery();

		while (rs.next()) {
			String idLopHoc = rs.getString("idLopHoc");
			String idNhom = rs.getString("idNhom");
			String idBox = rs.getString("idBox");
			String idTinNhan = rs.getString("idTinNhan");
			String idNguoiGui = rs.getString("idNguoiGui");
			String NoiDungTinNhan = rs.getString("NoiDungTinNhan");
			String fileDinhKem = rs.getString("fileDinhKem");
			String HoTen = svbo.getHoTenSinhVien(idNguoiGui);
			String AnhDaiDien = svbo.getAnhDaiDien(idNguoiGui);
			if (idNguoiGui.startsWith("GV")) {
				HoTen = gvbo.getHoTenGiangVien(idNguoiGui);
				AnhDaiDien = gvbo.getAnhDaiDienGV(idNguoiGui);
			}
//			String HoTen = rs.getString("HoTen");
			boolean isGVNT = rs.getBoolean("isGVNT");
			ViewTinNhan tn = new ViewTinNhan(idLopHoc, idNhom, idBox, idTinNhan, idNguoiGui, NoiDungTinNhan,
					fileDinhKem, HoTen, isGVNT, AnhDaiDien);
			messages.add(tn);
		}
		return messages;
	}

	public String TaoIdMessage() throws Exception {
		String Id = "";
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		String sql = "select MAX(idTinNhan) from TinNhan";
		PreparedStatement cmd = cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			Id = rs.getString(1);
		}
		rs.close();
		cmd.close();
		int newId = 1;
		if (Id != null) {
			String numberPart = Id.replaceAll("\\D+", "");
			if (!numberPart.isEmpty()) {
				newId = Integer.parseInt(numberPart) + 1;
			}
		}
		return "TN" + String.format("%04d", newId);
	}

	public void insertMessageClassFile(String idTinNhan, String idNguoiGui, String NoiDungTinNhan, String file,
			String idBox) throws Exception {
//		con.ConnectionDB();
		Connection cn = ketNoiad.KetNoiGetter.getInstance().getCn();
		if (file == null || file.trim().isEmpty()) {
			file = null;
		}
		String sql = "INSERT INTO TinNhan (idTinNhan, idNguoiGui, NoiDungTinNhan, fileDinhKem, idBox, NgayGui) VALUES (?,?,?,?,?, GETDATE())";

		try (PreparedStatement cmd = cn.prepareStatement(sql)) {
			cmd.setString(1, idTinNhan);
			cmd.setString(2, idNguoiGui);
			cmd.setString(3, NoiDungTinNhan);
			cmd.setString(4, file);
			cmd.setString(5, idBox);
			cmd.executeUpdate();
		}
	}
}
