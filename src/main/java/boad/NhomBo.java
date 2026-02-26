package boad;

import java.util.List;

import Daoad.NhomDao;

public class NhomBo {
	NhomDao d = new NhomDao();
	public int deleteNhomLopHoc(String ml) throws Exception{
		return d.deleteNhomLopHoc(ml);
	}
	public List<String> getDSidNhom(String ml) throws Exception{
		return d.getDSidNhom(ml);
	}


}
