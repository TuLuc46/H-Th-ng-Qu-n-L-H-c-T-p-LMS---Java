package boad;

import java.util.List;

import Daoad.BaiTapDao;

public class BaiTapBo {
	BaiTapDao d = new BaiTapDao();
	public int deleteBaiTapLopHoc(String ml) throws Exception{
		return d.deleteBaiTapLopHoc(ml);
	}
	public List<String> getDSidBaiTap(String ml) throws Exception{
		return d.getDSidBaiTap(ml);
	}


}
