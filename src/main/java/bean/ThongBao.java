package bean;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ThongBao {
	private String idThongBao;
	private String idLopHoc;
	private String idGiangVien;
	private String NoiDungThongBao;
	private Date NgayThongBao;
	private String TieuDeThongBao;
	private String FileDinhKem;
	public ThongBao(String idThongBao, String noiDungThongBao, Date ngayThongBao, String tieuDeThongBao,
			String fileDinhKem) {
		super();
		this.idThongBao = idThongBao;
		NoiDungThongBao = noiDungThongBao;
		NgayThongBao = ngayThongBao;
		TieuDeThongBao = tieuDeThongBao;
		FileDinhKem = fileDinhKem;
	}
}

