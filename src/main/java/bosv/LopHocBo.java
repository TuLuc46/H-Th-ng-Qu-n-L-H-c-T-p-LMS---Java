package bosv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Date;

import beansv.BaiNopBaiTap;
import beansv.BaiTap;
import beansv.Hoc;
import beansv.Nhom;
import beansv.SinhVien;
import beansv.ThongBao;
import beansv.ViewNhom;
import beansv.ViewThongTinSinhVienNhom;
import beansv.ViewTinNhan;
import daosv.KetNoiGetter;
import daosv.LopHocDao;

public class LopHocBo {
	LopHocDao lhdao = new LopHocDao();

	public String getTenLopHoc(String idLopHoc) throws Exception {
		return lhdao.getTenLopHoc(idLopHoc);
	}

	public String getTenNhom(String idNhom) throws Exception {
		return lhdao.getTenNhom(idNhom);
	}

	public String getIDNhom(String idLopHoc, String idSinhVien) throws Exception {
		return lhdao.getIDNhom(idLopHoc, idSinhVien);
	}

	public ArrayList<ViewThongTinSinhVienNhom> getDanhSachSinhVienNhom(String idLopHoc, String idNhom,
			boolean TrangThaiVaoNhom) throws Exception {
		return lhdao.getDanhSachSinhVienNhom(idLopHoc, idNhom, TrangThaiVaoNhom);
	}
// mới sửa
	public ArrayList<ViewThongTinSinhVienNhom> getDanhSachSinhVienLop(String idLopHoc) throws Exception {
		return lhdao.getDanhSachSinhVienLop(idLopHoc);
	}

	public ArrayList<String> getDanhSachIDSinhVienNhom(String idLopHoc, String idNhom) throws Exception {
		return lhdao.getDanhSachIDSinhVienNhom(idLopHoc, idNhom);
	}

	public ArrayList<String> getDanhSachTenNhomCuaLop(String idLopHoc) throws Exception {
		return lhdao.getDanhSachTenNhomCuaLop(idLopHoc);
	}
	public ArrayList<ThongBao> getThongBao(String IDSinhVien){
		return lhdao.getThongBao(IDSinhVien);
	}
	public ArrayList<ThongBao> getNoiDungThongBao(String idThongBao) throws Exception {
		return lhdao.getNoiDungThongBao(idThongBao);
	}

	public ArrayList<BaiTap> getNoiDungBaiTap(String idBaiTap) throws Exception {
		return lhdao.getNoiDungBaiTap(idBaiTap);
	}

	public String KiemTraDaNopBaiChua(String idBaiTap, String idSinhVien) throws Exception {
		return lhdao.KiemTraDaNopBaiChua(idBaiTap, idSinhVien);
	}

	public boolean XoaNhom(String idNhom) throws Exception {
		return lhdao.XoaNhom(idNhom);
	}

	public Hoc KiemTraNhomCuaSinhVien(String idLopHoc, String idSinhVien) throws Exception {
		return lhdao.KiemTraNhomCuaSinhVien(idLopHoc, idSinhVien);
	}

	public String KiemTraVaiTroNhomSinhVien(String idLopHoc, String idSinhVien) throws Exception {
		return lhdao.KiemTraVaiTroNhomSinhVien(idLopHoc, idSinhVien);
	}

	public boolean KiemTraTrangThaiVaoNhom(String idLopHoc, String idSinhVien) throws Exception {
		return lhdao.KiemTraTrangThaiVaoNhom(idLopHoc, idSinhVien);
	}

	public boolean KiemTraTrangThaiNhom(String idLopHoc, String idNhom) throws Exception {
		return lhdao.KiemTraTrangThaiNhom(idLopHoc, idNhom);
	}

	public ArrayList<ViewNhom> getDanhSachNhom(String idLopHoc) throws Exception {
		return lhdao.getDanhSachNhom(idLopHoc);
	}
	public ArrayList<ViewNhom> getDanhSachNhomDuyetHayChua(String idLopHoc, boolean trangThai) throws Exception {
		return lhdao.getDanhSachNhomDuyetHayChua(idLopHoc, trangThai);
	}

	public boolean updateSinhVienNhom(String idSinhVien, String idLopHoc, String role, String idNhom,
			boolean TrangThaiVaoNhom) throws Exception {
		return lhdao.updateSinhVienNhom(idSinhVien, idLopHoc, role, idNhom, TrangThaiVaoNhom);
	}

	public boolean HuyFileBaiNop(String idSinhVien, String idBaiTap) throws Exception {
		return lhdao.HuyFileBaiNop(idSinhVien, idBaiTap);
	}

	public boolean updateKhongDuyetSinhVienNhom(String idSinhVien, String idLopHoc, String role, String idNhom,
			String TrangThaiVaoNhom) throws Exception {
		return lhdao.updateKhongDuyetSinhVienNhom(idSinhVien, idLopHoc, role, idNhom, TrangThaiVaoNhom);
	}

	public boolean taoNhomMoi(String idNhom, String idLopHoc, String nhiemVu, String tenNhom) throws Exception {
		return lhdao.taoNhomMoi(idNhom, idLopHoc, nhiemVu, tenNhom);
	}
	public boolean DuyetNhom(String idNhom, String idLopHoc) throws Exception {
		return lhdao.DuyetNhom(idNhom, idLopHoc);
	}
	public int demSoLuongThanhVienLop(String idLopHoc) throws Exception {
		return lhdao.demSoLuongThanhVienLop(idLopHoc);
	}

	public String TaoIdNhom() throws Exception {
		return lhdao.TaoIdNhom();
	}

	public String TaoIdBox() throws Exception {
		return lhdao.TaoIdBox();
	}

	public int demSoLuongThanhVienNhom(String idLopHoc, String idNhom, boolean TrangThaiVaoNhom) throws Exception {
		return lhdao.demSoLuongThanhVienNhom(idLopHoc, idNhom, TrangThaiVaoNhom);
	}

	public int demSoLuongNhomCuaLop(String idLopHoc) throws Exception {
		return lhdao.demSoLuongNhomCuaLop(idLopHoc);
	}

	public boolean ThemNhomMoiVaoLop(String idSinhVien, String idLopHoc, String Role, String idNhom,
			boolean trangThaiVaoNhom) throws Exception {
		return lhdao.ThemNhomMoiVaoLop(idSinhVien, idLopHoc, Role, idNhom, trangThaiVaoNhom);
	}

	public boolean ThemBoxMoi(String idBox, String idLopHoc, String TenBox, String idNhom, String isGVNT)
			throws Exception {
		return lhdao.ThemBoxMoi(idBox, idLopHoc, TenBox, idNhom, isGVNT);
	}

	public boolean XoaBox(String idBox) throws Exception {
		return lhdao.XoaBox(idBox);
	}

	public boolean XoaTinNhanBox(String idBox) throws Exception {
		return lhdao.XoaTinNhanBox(idBox);
	}

	public String getIdBox(String idLopHoc, String idNhom) throws Exception {
		return lhdao.getIdBox(idLopHoc, idNhom);
	}
	public String getIdBoxClass(String idlop) throws Exception {
		return lhdao.getIdBoxClass(idlop);
	}

	public ArrayList<BaiTap> getBaiTap(String IDLopHoc) {
		return lhdao.getBaiTap(IDLopHoc);
	}

	public boolean ThemBaiNopBaiTap(String idBaiNop, String idBaiTap, String idSinhVien, String fileNopBai) throws Exception {
		return lhdao.ThemBaiNopBaiTap(idBaiNop, idBaiTap, idSinhVien, fileNopBai);
	}

	public boolean updateBaiNopBaiTap(String idBaiNop, String fileNopBai) throws Exception {
		return lhdao.updateBaiNopBaiTap(idBaiNop, fileNopBai);
	}

	public String CheckBaiNopBaiTapSinhVien(String idSinhVien, String idBaiTap) throws Exception {
		return lhdao.CheckBaiNopBaiTapSinhVien(idSinhVien, idBaiTap);
	}

	public String TaoIdBaiNop() throws Exception {
		return lhdao.TaoIdBaiNop();
	}
	
	// Phuowng
	public ArrayList<ViewTinNhan> getMessagesClass(String idLopHoc) throws Exception{
		return lhdao.getMessagesClass(idLopHoc);
	}
	public String TaoIdMessage() throws Exception {
		return lhdao.TaoIdMessage();
	}
	public void insertMessageClassFile(String idTinNhan, String idNguoiGui, String NoiDungTinNhan, String file,
			String idBox) throws Exception {
		lhdao.insertMessageClassFile(idTinNhan, idNguoiGui, NoiDungTinNhan, file, idBox);
	}
	public String getIdBoxGVNT(String idLopHoc) throws Exception {
		return lhdao.getIdBoxGVNT(idLopHoc);
	}
	public ArrayList<ViewTinNhan> getMessagesGVNT() throws Exception{
		return lhdao.getMessagesGVNT();
	}
	public String getBoxChatInGroup(String idNhom) throws Exception {
		return lhdao.getBoxChatInGroup(idNhom);
	}
	public ArrayList<ViewTinNhan> getMessagesGroup(String idNhom) throws Exception {
		return lhdao.getMessagesGroup(idNhom);
	}
}
