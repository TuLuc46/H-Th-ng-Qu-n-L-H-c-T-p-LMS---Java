package bean;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(access = AccessLevel.PRIVATE)
public class ViewTinNhan {
	String idLopHoc;
	String idNhom;
	String idBox;
	String idTinNhan;
	String idNguoiGui;
	String NoiDungTinNhan;
	String fileDinhKem;
	String HoTen;
	boolean isGVNT;
	String AnhDaiDien;
}
