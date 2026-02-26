package boad;

import Daoad.TinNhanDao;

public class TinNhanBo {
	TinNhanDao d= new TinNhanDao();
	public int deleteTinNhanBox(String idBox) throws Exception{
		return d.deleteTinNhanBox(idBox);
	}

}
