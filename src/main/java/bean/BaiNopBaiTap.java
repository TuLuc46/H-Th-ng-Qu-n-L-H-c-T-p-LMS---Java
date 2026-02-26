package bean;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaiNopBaiTap {
	private String idBaiNop;
	private String idBaiTap;
	private String idSinhVien;
	private String fileNopBai;
	private Date NgayNopBai;
	private String NoiDungNop;

}
