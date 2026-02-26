package beansv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewNhom {
	private String idNhom;
	private String idLopHoc;
	private String NhiemVu;
	private String TenNhom;
	private boolean TrangThai;
	private int SoThanhVien;
}
