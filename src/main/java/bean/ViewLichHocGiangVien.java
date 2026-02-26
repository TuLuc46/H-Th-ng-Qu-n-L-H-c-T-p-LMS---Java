package bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewLichHocGiangVien {
	private String idGiangVien;
	private String idLopHoc;
	private String TenLopHoc;
	private String LichHoc;
}
