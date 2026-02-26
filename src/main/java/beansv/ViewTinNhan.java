package beansv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewTinNhan {
	private String idLopHoc;
	private String idNhom;
	private String idBox;
	private String idTinNhan;
	private String idNguoiGui;
	private String NoiDungTinNhan;
	private String fileDinhKem;
	private String HoTen;
	private boolean isGVNT;
	private String AnhDaiDien;
}
