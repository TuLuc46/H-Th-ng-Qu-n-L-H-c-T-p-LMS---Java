package bean;

import java.util.Date;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(access = AccessLevel.PRIVATE)
public class DsSvNopBt {
	String idSinhVien;
	String hoTen;
	Date ngayNop;
	Boolean trangThai;
	String fileNopBai;
}

