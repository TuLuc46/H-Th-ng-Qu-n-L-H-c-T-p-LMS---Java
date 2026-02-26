package boad;

import Daoad.ThongBaoDao;

public class ThongBaoBo {
	ThongBaoDao d = new ThongBaoDao();
	public int deleteThongBaoLopHoc(String ml) throws Exception{
		return d.deleteThongBaoLopHoc(ml);
	}

}
