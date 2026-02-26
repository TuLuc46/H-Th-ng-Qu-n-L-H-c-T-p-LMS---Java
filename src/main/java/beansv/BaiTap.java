package beansv;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaiTap {
	
	private String idBaiTap;
	private String idGiangVien;
	private String idLopHoc;
	private String TenBT;
	private Date NgayRaBai;
	private Date HanNop;
	private String TaiLieuBaiTap;
	private String NoiDungBaiTap;
	
}
