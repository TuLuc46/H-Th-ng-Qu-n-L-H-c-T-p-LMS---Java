package bogv;


import java.util.ArrayList;

import bean.ThongBao;
import daogv.ThongBaoDao;

public class ThongBaoBo {
	ThongBaoDao tbd= new ThongBaoDao();
	public ArrayList<ThongBao> getds(String idGiangVien,String idLopHoc) throws Exception{
		return tbd.getthongbao(idGiangVien, idLopHoc);
	}
	public ArrayList<ThongBao> TBCT(String idThongBao) {
		return tbd.ctthongbap(idThongBao);
	}
	public int Them(String idThongBao,String file,String TieuDe,String NoiDung,String idLopHoc,String idGiangVien) {
		return tbd.ThemThongBao(idThongBao, file, TieuDe, NoiDung, idLopHoc, idGiangVien);
	}
	public String themidtb() {
		return tbd.themID();
	}
	public void Xoa(String idThongBao) {
		tbd.XoaTB(idThongBao);
	}
}

