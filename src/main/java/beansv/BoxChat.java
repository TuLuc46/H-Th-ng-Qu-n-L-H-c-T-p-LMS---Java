package beansv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoxChat {
	private String idBox;
	private String idLopHoc;
	private String TenBox;
	private String idNhom;
	private boolean isGVNT;
}
