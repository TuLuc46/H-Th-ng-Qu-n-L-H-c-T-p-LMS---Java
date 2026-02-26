package boad;

import java.sql.Date;

import Daoad.SinhVienDao;
import bean.SinhVien;

public class SinhVienBo {
	SinhVienDao svd = new SinhVienDao();
	public SinhVien getDangNhap(String un, String mk) throws Exception{
		return svd.getDangNhap(un, mk);
	}
	public int addSinhVien(String idSinhVien,String HoTen, String Email, String Khoa,int NamNhapHoc,java.sql.Date NgaySinh,boolean GioiTinh, String MatKhauSV) throws Exception{
		return svd.addSinhVien(idSinhVien, HoTen, Email, NamNhapHoc, Khoa, NgaySinh, GioiTinh, MatKhauSV);
	}


}
