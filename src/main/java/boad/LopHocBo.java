package boad;

import java.sql.Date;
import java.util.Iterator;
import java.util.List;

import Daoad.LopHocDao;
import bean.LopHoc;

public class LopHocBo {
	LopHocDao ld = new LopHocDao();
	public List<LopHoc> getAll() throws Exception{
		return ld.getAll();
	}
	public int getSoLuongSinhVien(String id) throws Exception{
		return ld.getSoLuongSinhVien(id);
	}
	public List<LopHoc> TimKiemChuaDuyet(String key) throws Exception{
		return ld.TimKiemChuaDuyet(key);
	}
	public List<LopHoc> TimKiemDaDuyet(String key) throws Exception{
		return ld.TimKiemDaDuyet(key);
	}
	public boolean kiemTraID(String ml) throws Exception{
		return ld.kiemTraID(ml);
	}
	public int deleteLopHoc(String ml) throws Exception{
		return ld.deleteLopHoc(ml);
	}
	public int updateLopHoc(String ml, String tl, String idGV, String lh, Date NgayKetThuc) throws Exception{
		return ld.updateLopHoc(ml, tl, idGV, lh, NgayKetThuc);
	}
	public List<LopHoc> getDSDaDuyet() throws Exception{
		return ld.getDSDaDuyet();
	}
	public List<LopHoc> getDSChuaDuyet() throws Exception{
		return ld.getDSChuaDuyet();
	}
	public int DuyetLopHoc(String ml) throws Exception{
		return ld.DuyetLopHoc(ml);
	}
	public int addLopHoc(String idLopHoc, String TenLopHoc, String idGiangVien, String LichHoc, Date NgayKetThuc) throws Exception{
		return ld.addLopHoc(idLopHoc, TenLopHoc, idGiangVien, LichHoc, NgayKetThuc);
	}

	public static void main(String[] args) {
		LopHocDao n = new LopHocDao();
		try {
			List<LopHoc> k = n.getAll();
			for(LopHoc d:k) {
				System.out.println(d.getIdGiangVien());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
