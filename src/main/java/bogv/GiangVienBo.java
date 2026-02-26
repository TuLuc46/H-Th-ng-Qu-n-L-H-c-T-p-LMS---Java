package bogv;

import bean.GiangVien;
import daogv.GiangVienDao;

public class GiangVienBo {
	GiangVienDao gvd = new GiangVienDao();
	public GiangVien getDangNhap(String un, String mk) throws Exception{
		return gvd.getDangNhap(un, mk);
	}
	public String tengv(String un)throws Exception {

		return gvd.TenGV(un);
	}
	public int doiMK(String mkc, String mkm,String idGiangVien) {
		return gvd.doimk(mkc, mkm, idGiangVien);
	}
	public void thaydoianh(String namefile,String idGiangVien) {
		gvd.thaydoi(namefile, idGiangVien);
	}
	public String tenfilecu(String idGiangVien) {
		return gvd.tenfilecu(idGiangVien);
	}
	public String getHoTenGiangVien(String idGiangVien) throws Exception {
		return gvd.getHoTenGiangVien(idGiangVien);
	}
	public String getAnhDaiDienGV(String idGiangVien) throws Exception {
		return gvd.getAnhDaiDienGV(idGiangVien);
	}
}

