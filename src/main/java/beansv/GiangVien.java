package beansv;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiangVien {
	private String idGiangVien;
	private String HoTen;
	private String Email;
	private String TenTruong;
	private String Khoa;
	private boolean GioiTinh;
	private Date NgaySinh;
	private String MatKhauGV;
	private String AnhDaiDien;
}
