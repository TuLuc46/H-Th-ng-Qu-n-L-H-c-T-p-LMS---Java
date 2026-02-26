package bean;


import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LopHoc {
	private String idLopHoc;
	private String TenLopHoc;
	private String idGiangVien;
	private String LichHoc;
	private Date NgayTao;
	private Date NgayKetThuc;
	
}

