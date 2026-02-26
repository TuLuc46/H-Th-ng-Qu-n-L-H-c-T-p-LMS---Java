package boad;

import Daoad.HocDao;

public class HocBo {
	HocDao d = new HocDao();
	public int deleteHocLopHoc(String ml) throws Exception{
		return d.deleteHocLopHoc(ml);
	}
	public int addHoc(String idsv, String idlop) throws Exception{
		return d.addHoc(idsv, idlop);
	}

}
