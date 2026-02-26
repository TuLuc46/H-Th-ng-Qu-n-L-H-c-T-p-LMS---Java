package bogv;

import java.util.ArrayList;
import java.util.List;

import bean.LopHoc;
import bean.SinhVien;
import bean.ViewTinNhan;
import daogv.LopHocDAO;

public class LopHocBao {
	LopHocDAO lhDao = new LopHocDAO();
	public List<LopHoc> getLopHocByIdGiangVien(String IdGiangVien){
		return lhDao.getLopHocByIdGiangVien(IdGiangVien);
	}
	public ArrayList<SinhVien> DanhSach(String idLopHoc) throws Exception {
		return lhDao.DanhSach(idLopHoc);
	}
	public String TimNhom(String idSinhVien, String idLh) {
		return lhDao.TimNhom(idSinhVien,idLh);
	}
	public String getIdBoxGVNT(String idLopHoc) throws Exception {
		return lhDao.getIdBoxGVNT(idLopHoc);
	}
	public ArrayList<ViewTinNhan> getMessagesGVNT(String IdBox) throws Exception {
		return lhDao.getMessagesGVNT(IdBox);
	}
	public String TaoIdMessage() throws Exception {
		return lhDao.TaoIdMessage();
	}
	public void insertMessageClassFile(String idTinNhan, String idNguoiGui, String NoiDungTinNhan, String file,
			String idBox) throws Exception {
		lhDao.insertMessageClassFile(idTinNhan, idNguoiGui, NoiDungTinNhan, file, idBox);
	}
	public ArrayList<SinhVien> DanhSachSapXep(String idlophoc) throws Exception {
		return lhDao.DanhSachSapXep(idlophoc);
	}
}
