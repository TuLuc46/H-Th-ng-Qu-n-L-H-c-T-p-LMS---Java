package boad;

import Daoad.BaiNopBaiTapDao;

public class BaiNopBaiTapBo {
	BaiNopBaiTapDao d = new BaiNopBaiTapDao();
	public int deleteBaiNopBaiTap(String idBT) throws Exception{
		return d.deleteBaiNopBaiTap(idBT);
	}


}
