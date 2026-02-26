package bogv;

import bean.SinhVien;
import daogv.SinhVienDao;

public class SinhVienBo {
	SinhVienDao svd = new SinhVienDao();
	public SinhVien getDangNhap(String un, String mk) throws Exception{
		return svd.getDangNhap(un, mk);
	}
	public String getAnhDaiDien(String idSinhVien) throws Exception {
		return svd.getAnhDaiDien(idSinhVien);
	}
	public String getHoTenSinhVien(String idSinhVien) throws Exception {
		return svd.getHoTenSinhVien(idSinhVien);
	}
}
