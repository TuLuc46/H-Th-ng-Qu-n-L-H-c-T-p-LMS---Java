package bogv;

import java.util.ArrayList;

import bean.ViewLichHocGiangVien;
import daogv.ViewLichHocGiangVienDao;

public class ViewLichHocGiangVienBo {
	ViewLichHocGiangVienDao vdao= new ViewLichHocGiangVienDao();
	public ArrayList<ViewLichHocGiangVien> getdslophoc(String idGiangVien){
		var ls=new ArrayList<ViewLichHocGiangVien>();
		ls=vdao.getDanhSachLop(idGiangVien);
		return ls;
}
}

