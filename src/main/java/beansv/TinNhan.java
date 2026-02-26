package beansv;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class TinNhan {
	private String idTinNhan;
	private String idNguoiGui;
	private String NoiDungTinNhan;
	private String fileDinhKem;
	private String idBox;
	private Date NgayGui;
}
