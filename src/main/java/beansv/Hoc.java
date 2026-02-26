package beansv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Hoc {
	private String idSinhVien;
	private String idLopHoc;
	private String Role;
	private String idNhom;
	private boolean TrangThaiVaoNhom;
}
