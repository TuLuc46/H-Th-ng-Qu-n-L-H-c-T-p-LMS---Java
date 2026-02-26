package bean;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class SinhVien {
	private String idSinhVien;
	private String HoTen;
	private String Email;
	private String Khoa;
	private int NamNhapHoc;
	private Date NgaySinh;
	private boolean GioiTinh;
	private String MatKhauSV;
	private String AnhDaiDien;
	public SinhVien(String idSinhVien, String hoTen) {
		super();
		this.idSinhVien = idSinhVien;
		HoTen = hoTen;
	}
	
	
}
