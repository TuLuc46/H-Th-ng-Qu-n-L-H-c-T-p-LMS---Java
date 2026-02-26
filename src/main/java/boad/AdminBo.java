package boad;

import Daoad.AdminDao;
import bean.Admin;

public class AdminBo {
	AdminDao ad = new AdminDao();
	public Admin getDangNhap(String un, String mk) throws Exception{
		return ad.getDangNhap(un, mk);
	}
}
