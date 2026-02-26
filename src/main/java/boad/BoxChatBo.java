package boad;

import java.util.List;

import Daoad.BoxChatDao;

public class BoxChatBo {
	BoxChatDao d = new BoxChatDao();
	public int deleteBoxChatNhom(String idnhom) throws Exception{
		return d.deleteBoxChatLopHoc(idnhom);
	}
	public List<String> getDSidBoxChatNhom(String idnhom) throws Exception{
		return d.getDSidBoxChatNhom(idnhom);
	}
	public String getIdBoxLopHoc(String ml) throws Exception{
		return d.getIdBoxLopHoc(ml);
	}
	public int addBoxChat(String idBox,String idLopHoc, String TenBox, String idNhom, Boolean gvNT) throws Exception{
		return d.addBoxChat(idBox, idLopHoc, TenBox, idNhom, gvNT);
	}
	public String TaoIdBox() throws Exception {
		return d.TaoIdBox();
	}

}
