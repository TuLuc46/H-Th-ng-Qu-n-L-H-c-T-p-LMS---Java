package beansv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewThongTinSinhVienNhom {
	private String idSinhVien;
	private String HoTen;
	private String idLopHoc;
	private String idNhom;
	private boolean TrangThaiVaoNhom;

}
