package beansv;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewLichHocSinhVien {
	private String idSinhVien;
	private String idLopHoc;
	private String TenLopHoc;
	private String LichHoc;
	private Date NgayTao;
}
