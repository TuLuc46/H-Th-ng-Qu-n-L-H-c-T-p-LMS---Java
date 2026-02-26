package daosv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.text.View;

import beansv.BaiNopBaiTap;
import beansv.BaiTap;
import beansv.Hoc;
import beansv.Nhom;
import beansv.SinhVien;
import beansv.ThongBao;
import beansv.ViewNhom;
import beansv.ViewThongTinSinhVienNhom;
import beansv.ViewTinNhan;
import bosv.GiangVienBo;
import bosv.SinhVienBo;

public class LopHocDao {
	public String getTenLopHoc(String idLopHoc) throws Exception {
		String tenLop = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select TenLopHoc from LopHoc where idLopHoc = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			tenLop = rs.getString(1);
		}
		rs.close();
		return tenLop;
	}

	public String getTenNhom(String idNhom) throws Exception {
		String tenNhom = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select TenNhom from Nhom where idNhom = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idNhom);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			tenNhom = rs.getString(1);
		}
		rs.close();
		return tenNhom;
	}

	public String getIDNhom(String idLopHoc, String idSinhVien) throws Exception {
		String idNhom = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idNhom from Hoc where idLopHoc = ? and idSinhVien = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idNhom = rs.getString(1);
		}
		rs.close();
		return idNhom;
	}

	public ArrayList<String> getDanhSachTenNhomCuaLop(String idLopHoc) throws Exception {
		ArrayList<String> dsTenNhomCuaLop = new ArrayList<String>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select TenNhom from Nhom where idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String sv = rs.getString(1);
			dsTenNhomCuaLop.add(sv);
		}
		rs.close();
		return dsTenNhomCuaLop;
	}

	public ArrayList<ViewThongTinSinhVienNhom> getDanhSachSinhVienNhom(String IdLopHoc, String idNhom,
			boolean TrangThaiVaoNhom) throws Exception {
		ArrayList<ViewThongTinSinhVienNhom> dsSinhVien = new ArrayList<ViewThongTinSinhVienNhom>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_ThongTinSinhVienNhom where idLopHoc = ? and idNhom = ? and TrangThaiVaoNhom = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, IdLopHoc);
		cmd.setString(2, idNhom);
		cmd.setBoolean(3, TrangThaiVaoNhom);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String idSinhVien = rs.getString(1);
			String HoTen = rs.getString(2);
			String idLopHoc = rs.getString(3);
			String IdNhom = rs.getString(4);
			boolean trangThaiVaoNhom = rs.getBoolean(5);
			dsSinhVien.add(new ViewThongTinSinhVienNhom(idSinhVien, HoTen, idLopHoc, IdNhom, trangThaiVaoNhom));
		}
		rs.close();
		return dsSinhVien;
	}

// mới sửa
	public ArrayList<ViewThongTinSinhVienNhom> getDanhSachSinhVienLop(String idLopHoc) throws Exception {
		ArrayList<ViewThongTinSinhVienNhom> dsSinhVienLop = new ArrayList<ViewThongTinSinhVienNhom>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_ThongTinSinhVienNhom where idLopHoc = ? ORDER BY RIGHT(HoTen, CHARINDEX(' ', REVERSE(HoTen)) - 1), HoTen; ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String idSinhVien = rs.getString(1);
			String HoTen = rs.getString(2);
			String IdLopHoc = rs.getString(3);
			String IdNhom = rs.getString(4);
			boolean trangThaiVaoNhom = rs.getBoolean(5);
			dsSinhVienLop.add(new ViewThongTinSinhVienNhom(idSinhVien, HoTen, idLopHoc, IdNhom, trangThaiVaoNhom));
		}
		rs.close();
		return dsSinhVienLop;
	}

	public ArrayList<String> getDanhSachIDSinhVienNhom(String idLopHoc, String idNhom) throws Exception {
		ArrayList<String> dsIDSinhVienNhom = new ArrayList<String>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from Hoc where idLopHoc = ? and idNhom = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idNhom);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			dsIDSinhVienNhom.add(rs.getString(1));
		}
		rs.close();
		return dsIDSinhVienNhom;
	}

	public ArrayList<ThongBao> getThongBao(String IDLopHoc) {
		var lst = new ArrayList();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		try {
			PreparedStatement stmt = cnn
					.prepareStatement("select * from ThongBao where idLopHoc = ? ORDER BY idThongBao DESC");
			stmt.setString(1, IDLopHoc);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String idThongBao = rs.getString(1);
				String idLopHoc = rs.getString(2);
				String idGiangVien = rs.getString(3);
				String NoiDungThongBao = rs.getString(4);
				Date NgayThongBao = rs.getDate(5);
				String TieuDeThongBao = rs.getString(6);
				String FileDinhKem = rs.getString(7);
				ThongBao tb = new ThongBao(idThongBao, idLopHoc, idGiangVien, NoiDungThongBao, NgayThongBao,
						TieuDeThongBao, FileDinhKem);
				lst.add(tb);
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lst;
	}

	public ArrayList<ThongBao> getNoiDungThongBao(String idThongBao) throws Exception {
		ArrayList<ThongBao> dsThongBao = new ArrayList<ThongBao>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from ThongBao where idThongBao = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idThongBao);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			String IdThongBao = rs.getString(1);
			String idLopHoc = rs.getString(2);
			String idGiangVien = rs.getString(3);
			String NoiDungThongBao = rs.getString(4);
			Date NgayThongBao = rs.getDate(5);
			String TieuDeThongBao = rs.getString(6);
			String FileDinhKem = rs.getString(7);
			dsThongBao.add(new ThongBao(IdThongBao, idLopHoc, idGiangVien, NoiDungThongBao, NgayThongBao,
					TieuDeThongBao, FileDinhKem));
		}
		rs.close();
		return dsThongBao;
	}

	public ArrayList<BaiTap> getNoiDungBaiTap(String idBaiTap) throws Exception {
		ArrayList<BaiTap> dsBaiTap = new ArrayList<BaiTap>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from BaiTap where idBaiTap = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBaiTap);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			String IdBaiTap = rs.getString(1);
			String idGiangVien = rs.getString(2);
			String idLopHoc = rs.getString(3);
			String TenBT = rs.getString(4);
			Date NgayRaBai = rs.getDate(5);
			Date HanNop = rs.getDate(6);
			String TaiLieuBaiTap = rs.getString(7);
			String NoiDungBaiTap = rs.getString(8);
			dsBaiTap.add(new BaiTap(IdBaiTap, idGiangVien, idLopHoc, TenBT, NgayRaBai, HanNop, TaiLieuBaiTap,
					NoiDungBaiTap));
		}
		rs.close();
		return dsBaiTap;
	}

	public String KiemTraDaNopBaiChua(String idBaiTap, String idSinhVien) throws Exception {
		String file = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select fileNopBai from BaiNopBaiTap where idBaiTap = ? and idSinhVien = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBaiTap);
		cmd.setString(2, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			file = rs.getString(1);
		}
		rs.close();
		return file;
	}

	public Hoc KiemTraNhomCuaSinhVien(String idLopHoc, String idSinhVien) throws Exception {
		Hoc sv = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from Hoc where idLopHoc = ? and idSinhVien = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			String IdSinhVien = rs.getString(1);
			String IdLopHoc = rs.getString(2);
			String VaiTro = rs.getString(3);
			String idNhom = rs.getString(4);
			boolean TrangThaiNhom = rs.getBoolean(5);
			sv = new Hoc(IdSinhVien, IdLopHoc, VaiTro, idNhom, TrangThaiNhom);
		}
		rs.close();
		return sv;
	}

	public String KiemTraVaiTroNhomSinhVien(String idLopHoc, String idSinhVien) throws Exception {
		String vaiTro = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select Role from Hoc where idLopHoc = ? and idSinhVien = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			vaiTro = rs.getString(1);
		}
		rs.close();
		return vaiTro;
	}

	public boolean XoaNhom(String idNhom) throws Exception {
		boolean isDeleted = false;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "DELETE FROM Nhom WHERE idNhom = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idNhom);
		int rowsAffected = cmd.executeUpdate();
		if (rowsAffected > 0) {
			isDeleted = true;
		}
		cmd.close();
		return isDeleted;
	}

	public boolean KiemTraTrangThaiVaoNhom(String idLopHoc, String idSinhVien) throws Exception {
		boolean trangThai = false;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select TrangThaiVaoNhom from Hoc where idLopHoc = ? and idSinhVien = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idSinhVien);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			trangThai = rs.getBoolean(1);
		}
		rs.close();
		return trangThai;
	}

	public boolean KiemTraTrangThaiNhom(String idLopHoc, String idNhom) throws Exception {
		boolean trangThai = false;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select TrangThai from Nhom where idLopHoc = ? and idNhom = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idNhom);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			trangThai = rs.getBoolean(1);
		}
		rs.close();
		return trangThai;
	}

	public String CheckBaiNopBaiTapSinhVien(String idSinhVien, String idBaiTap) throws Exception {
		String idBaiNop = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "	select IdBaiNop from BaiNopBaiTap where idSinhVien = ? and idBaiTap = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		cmd.setString(2, idBaiTap);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idBaiNop = rs.getString(1);
		}
		rs.close();
		return idBaiNop;
	}

	public ArrayList<ViewNhom> getDanhSachNhom(String idLopHoc) throws Exception {
		ArrayList<ViewNhom> dsNhom = new ArrayList<ViewNhom>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_Nhom where idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String idNhom = rs.getString(1);
			String IdLopHoc = rs.getString(2);
			String NhiemVu = rs.getString(3);
			String TenNhom = rs.getString(4);
			boolean TrangThai = rs.getBoolean(5);
			int SoThanhVien = rs.getInt(6);
			dsNhom.add(new ViewNhom(idNhom, IdLopHoc, NhiemVu, TenNhom, TrangThai, SoThanhVien));
		}
		rs.close();
		return dsNhom;
	}

	public ArrayList<ViewNhom> getDanhSachNhomDuyetHayChua(String idLopHoc, boolean trangThai) throws Exception {
		ArrayList<ViewNhom> dsNhom = new ArrayList<ViewNhom>();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_Nhom where idLopHoc = ? and TrangThai = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setBoolean(2, trangThai);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String idNhom = rs.getString(1);
			String IdLopHoc = rs.getString(2);
			String NhiemVu = rs.getString(3);
			String TenNhom = rs.getString(4);
			boolean TrangThai = rs.getBoolean(5);
			int SoThanhVien = rs.getInt(6);
			dsNhom.add(new ViewNhom(idNhom, IdLopHoc, NhiemVu, TenNhom, TrangThai, SoThanhVien));
		}
		rs.close();
		return dsNhom;
	}

	public boolean HuyFileBaiNop(String idSinhVien, String idBaiTap) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE BaiNopBaiTap SET fileNopBai = ?, NgayNopBai = ? WHERE idSinhVien = ? and idBaiTap = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, null);
		cmd.setString(2, null);
		cmd.setString(3, idSinhVien);
		cmd.setString(4, idBaiTap);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
	}

	public boolean updateSinhVienNhom(String idSinhVien, String idLopHoc, String role, String idNhom,
			boolean TrangThaiVaoNhom) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE dbo.Hoc SET Role = ?, idNhom = ?, TrangThaiVaoNhom = ? WHERE idSinhVien = ? and idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, role);
		cmd.setString(2, idNhom);
		cmd.setBoolean(3, TrangThaiVaoNhom);
		cmd.setString(4, idSinhVien);
		cmd.setString(5, idLopHoc);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
	}

	public boolean ThemBaiNopBaiTap(String idBaiNop, String idBaiTap, String idSinhVien, String fileNopBai)
			throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "insert into BaiNopBaiTap (IdBaiNop, idBaiTap, idSinhVien, fileNopBai, NgayNopBai) VALUES (?, ?, ?, ?, GETDATE())";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBaiNop);
		cmd.setString(2, idBaiTap);
		cmd.setString(3, idSinhVien);
		cmd.setString(4, fileNopBai);
		int rowsUpdated = cmd.executeUpdate();
		return rowsUpdated > 0;
	}

	public boolean updateBaiNopBaiTap(String idBaiNop, String fileNopBai) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE BaiNopBaiTap SET fileNopBai = ?, NgayNopBai = GETDATE() WHERE IdBaiNop = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, fileNopBai);
		cmd.setString(2, idBaiNop);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
	}

	public boolean updateKhongDuyetSinhVienNhom(String idSinhVien, String idLopHoc, String role, String idNhom,
			String TrangThaiVaoNhom) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "UPDATE dbo.Hoc SET Role = ?, idNhom = ?, TrangThaiVaoNhom = ? WHERE idSinhVien = ? and idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, role);
		cmd.setString(2, idNhom);
		cmd.setString(3, TrangThaiVaoNhom);
		cmd.setString(4, idSinhVien);
		cmd.setString(5, idLopHoc);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
	}

	public boolean taoNhomMoi(String idNhom, String idLopHoc, String nhiemVu, String tenNhom) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "INSERT INTO Nhom (idNhom, idLopHoc, NhiemVu, TenNhom, TrangThai) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idNhom);
		cmd.setString(2, idLopHoc);
		cmd.setString(3, nhiemVu);
		cmd.setString(4, tenNhom);
		cmd.setBoolean(5, false);

		int rowsInserted = cmd.executeUpdate();
		return rowsInserted > 0;
	}

	public boolean DuyetNhom(String idNhom, String idLopHoc) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "update Nhom set TrangThai = ? where idNhom = ? and idLopHoc = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setBoolean(1, true);
		cmd.setString(2, idNhom);
		cmd.setString(3, idLopHoc);
		int rowsUpdated = cmd.executeUpdate();
		cmd.close();
		return rowsUpdated > 0;
	}

	public int demSoLuongThanhVienLop(String idLopHoc) throws Exception {
		int soLuong = 0;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "SELECT COUNT(*) FROM Hoc where idLopHoc = ?";

		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			soLuong = rs.getInt(1);
		}
		rs.close();
		cmd.close();
		return soLuong;
	}

	public int demSoLuongThanhVienNhom(String idLopHoc, String idNhom, boolean TrangThaiVaoNhom) throws Exception {
		int soLuong = 0;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "SELECT COUNT(*) FROM Hoc where idLopHoc = ? and idNhom = ? and TrangThaiVaoNhom = ?";

		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idNhom);
		cmd.setBoolean(3, TrangThaiVaoNhom);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			soLuong = rs.getInt(1);
		}
		rs.close();
		cmd.close();
		return soLuong;
	}

	public String TaoIdNhom() throws Exception {
		String maxId = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String query = "SELECT MAX(idNhom) FROM Nhom";
		PreparedStatement stmt = cnn.prepareStatement(query);
		ResultSet rs = stmt.executeQuery();

		if (rs.next()) {
			maxId = rs.getString(1);
		}

		rs.close();
		stmt.close();
		int newId = 1;
		if (maxId != null && maxId.startsWith("N")) {
			newId = Integer.parseInt(maxId.substring(1)) + 1;
		}
		return "N" + String.format("%03d", newId);
	}

	public String TaoIdBox() throws Exception {
		String maxId = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String query = "SELECT MAX(idBox) FROM BoxChat";
		PreparedStatement stmt = cnn.prepareStatement(query);
		ResultSet rs = stmt.executeQuery();

		if (rs.next()) {
			maxId = rs.getString(1);
		}
		rs.close();
		stmt.close();
		int newId = 1;
		if (maxId != null) {
			String numberPart = maxId.replaceAll("\\D+", "");
			if (!numberPart.isEmpty()) {
				newId = Integer.parseInt(numberPart) + 1;
			}
		}
		return "BOX" + String.format("%03d", newId);
	}

	public String TaoIdBaiNop() throws Exception {
		String maxId = null;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String query = "SELECT MAX(IdBaiNop) FROM BaiNopBaiTap";
		PreparedStatement stmt = cnn.prepareStatement(query);
		ResultSet rs = stmt.executeQuery();

		if (rs.next()) {
			maxId = rs.getString(1);
		}
		rs.close();
		stmt.close();
		int newId = 1;
		if (maxId != null) {
			String numberPart = maxId.replaceAll("\\D+", "");
			if (!numberPart.isEmpty()) {
				newId = Integer.parseInt(numberPart) + 1;
			}
		}
		return "BN" + String.format("%04d", newId);
	}

	public int demSoLuongNhomCuaLop(String idLopHoc) throws Exception {
		int soLuong = 0;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select count(*) from Nhom where idLopHoc = ?";

		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			soLuong = rs.getInt(1);
		}
		rs.close();
		cmd.close();
		return soLuong;
	}

	public boolean ThemNhomMoiVaoLop(String idSinhVien, String idLopHoc, String Role, String idNhom,
			boolean trangThaiVaoNhom) throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();

		// Câu lệnh INSERT INTO để tạo nhóm
		String sql = "INSERT INTO Hoc (idSinhVien, idLopHoc, Role, idNhom, TrangThaiVaoNhom) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idSinhVien);
		cmd.setString(2, idLopHoc);
		cmd.setString(3, Role);
		cmd.setString(4, idNhom);
		cmd.setBoolean(5, trangThaiVaoNhom);

		// Thực thi lệnh SQL
		int rowsInserted = cmd.executeUpdate();
		cmd.close();

		return rowsInserted > 0; // Trả về true nếu thêm thành công
	}

	public boolean ThemBoxMoi(String idBox, String idLopHoc, String TenBox, String idNhom, String isGVNT)
			throws Exception {
		Connection cnn = KetNoiGetter.getInstance().getCnn();

		// Câu lệnh INSERT INTO để tạo nhóm
		String sql = "INSERT INTO BoxChat (idBox, idLopHoc, TenBox, idNhom, isGVNT) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBox);
		cmd.setString(2, idLopHoc);
		cmd.setString(3, TenBox);
		cmd.setString(4, idNhom);
		cmd.setString(5, isGVNT);

		// Thực thi lệnh SQL
		int rowsInserted = cmd.executeUpdate();
		cmd.close();

		return rowsInserted > 0; // Trả về true nếu thêm thành công
	}

	public boolean XoaBox(String idBox) throws Exception {
		boolean isDeleted = false;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "DELETE FROM BoxChat WHERE idBox = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBox);
		int rowsAffected = cmd.executeUpdate();
		if (rowsAffected > 0) {
			isDeleted = true;
		}
		cmd.close();
		return isDeleted;
	}

	public boolean XoaTinNhanBox(String idBox) throws Exception {
		boolean isDeleted = false;
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "DELETE FROM TinNhan WHERE idBox = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idBox);
		int rowsAffected = cmd.executeUpdate();
		if (rowsAffected > 0) {
			isDeleted = true;
		}
		cmd.close();
		return isDeleted;
	}

	public String getIdBox(String idLopHoc, String idNhom) throws Exception {
		String idBox = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idBox from BoxChat where idLopHoc = ? and idNhom = ?";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		cmd.setString(2, idNhom);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idBox = rs.getString(1);
		}
		rs.close();
		return idBox;
	}

	public String getIdBoxClass(String idlop) throws Exception {
		String idbox = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idBox from BoxChat where idLopHoc = ? and idNhom is null and isGVNT is null";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idlop);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idbox = rs.getString(1);
		}
		rs.close();
		return idbox;
	}

	public ArrayList<BaiTap> getBaiTap(String IDLopHoc) {
		var lst = new ArrayList();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		try {
			PreparedStatement stmt = cnn
					.prepareStatement("select * from BaiTap where idLopHoc = ? ORDER BY idBaiTap DESC");
			stmt.setString(1, IDLopHoc);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String idBaiTap = rs.getString(1);
				String idGiangVien = rs.getString(2);
				String idLopHoc = rs.getString(3);
				String TenBaiTap = rs.getString(4);
				Date NgayRaBai = rs.getDate(5);
				Date HanNop = rs.getDate(6);
				String TaiLieuBaiTap = rs.getString(7);
				String NoiDungBaiTap = rs.getString(8);
				BaiTap bt = new BaiTap(idBaiTap, idGiangVien, idLopHoc, TenBaiTap, NgayRaBai, HanNop, TaiLieuBaiTap,
						NoiDungBaiTap);
				lst.add(bt);
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return lst;
	}

	// Phuong

	public ArrayList<ViewTinNhan> getMessagesClass(String idLopHoc) throws Exception {
		ArrayList<ViewTinNhan> messages = new ArrayList<>();
		SinhVienBo svbo = new SinhVienBo();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_TinNhan where idLopHoc = ? AND idNhom is null  AND isGVNT is null";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String IdLopHoc = rs.getString("idLopHoc");
			String idNhom = rs.getString("idNhom");
			String idBox = rs.getString("idBox");
			String idTinNhan = rs.getString("idTinNhan");
			String idNguoiGui = rs.getString("idNguoiGui");
			String NoiDungTinNhan = rs.getString("NoiDungTinNhan");
			String fileDinhKem = rs.getString("fileDinhKem");
			String HoTen = svbo.getHoTenSinhVien(idNguoiGui);
			boolean isGVNT = rs.getBoolean("isGVNT");
			String AnhDaiDien = svbo.getAnhDaiDien(idNguoiGui);
			ViewTinNhan tn = new ViewTinNhan(IdLopHoc, idNhom, idBox, idTinNhan, idNguoiGui, NoiDungTinNhan,
					fileDinhKem, HoTen, isGVNT, AnhDaiDien);
			messages.add(tn);
		}
		return messages;
	}

	public String TaoIdMessage() throws Exception {
		String Id = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select MAX(idTinNhan) from TinNhan";
		PreparedStatement cmd = cnn.prepareStatement(sql);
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
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		if (file == null || file.trim().isEmpty()) {
			file = null;
		}
		String sql = "INSERT INTO TinNhan (idTinNhan, idNguoiGui, NoiDungTinNhan, fileDinhKem, idBox, NgayGui) VALUES (?,?,?,?,?, GETDATE())";

		try (PreparedStatement cmd = cnn.prepareStatement(sql)) {
			cmd.setString(1, idTinNhan);
			cmd.setString(2, idNguoiGui);
			cmd.setString(3, NoiDungTinNhan);
			cmd.setString(4, file);
			cmd.setString(5, idBox);
			cmd.executeUpdate();
		}
	}

	public String getIdBoxGVNT(String idLopHoc) throws Exception {
		String idbox = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idBox from BoxChat where idLopHoc = ? and isGVNT = N'true'";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idLopHoc);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idbox = rs.getString(1);
		}
		rs.close();
		return idbox;
	}

// sửa
	public ArrayList<ViewTinNhan> getMessagesGVNT() throws Exception {
		ArrayList<ViewTinNhan> messages = new ArrayList<>();
		GiangVienBo gvbo = new GiangVienBo();
		SinhVienBo svbo = new SinhVienBo();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_TinNhan where isGVNT = N'True'";
		PreparedStatement cmd = cnn.prepareStatement(sql);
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

	public String getBoxChatInGroup(String idNhom) throws Exception {
		String idbox = "";
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select idBox from BoxChat where idNhom=? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idNhom);
		ResultSet rs = cmd.executeQuery();
		if (rs.next()) {
			idbox = rs.getString(1);
		}
		return idbox;
	}

//sửa
	public ArrayList<ViewTinNhan> getMessagesGroup(String idNhom) throws Exception {
		ArrayList<ViewTinNhan> messages = new ArrayList<>();
		SinhVienBo svbo = new SinhVienBo();
		Connection cnn = KetNoiGetter.getInstance().getCnn();
		String sql = "select * from View_TinNhan where idNhom = ? ";
		PreparedStatement cmd = cnn.prepareStatement(sql);
		cmd.setString(1, idNhom);
		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			String idLopHoc = rs.getString("idLopHoc");
			String IdNhom = rs.getString("idNhom");
			String idBox = rs.getString("idBox");
			String idTinNhan = rs.getString("idTinNhan");
			String idNguoiGui = rs.getString("idNguoiGui");
			String NoiDungTinNhan = rs.getString("NoiDungTinNhan");
			String fileDinhKem = rs.getString("fileDinhKem");
			String HoTen = svbo.getHoTenSinhVien(idNguoiGui);
			boolean isGVNT = rs.getBoolean("isGVNT");
			String AnhDaiDien = svbo.getAnhDaiDien(idNguoiGui);
			ViewTinNhan tn = new ViewTinNhan(idLopHoc, IdNhom, idBox, idTinNhan, idNguoiGui, NoiDungTinNhan,
					fileDinhKem, HoTen, isGVNT, AnhDaiDien);
			messages.add(tn);
		}
		return messages;
	}
}

