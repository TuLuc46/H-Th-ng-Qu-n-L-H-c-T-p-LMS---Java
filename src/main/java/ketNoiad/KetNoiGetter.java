package ketNoiad;

import java.sql.Connection;
import java.sql.DriverManager;

import lombok.*;

public class KetNoiGetter {
	@Getter
	private  Connection cn;
    private String url = "jdbc:sqlserver://localhost:1433;databaseName=HQTHeThongHocTap;user=sa;password=123;trustServerCertificate=true";
	
	private KetNoiGetter() {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			cn = DriverManager.getConnection(url);
			System.out.println("Da ket noi DB");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static KetNoiGetter instance;
	
	public static KetNoiGetter getInstance() throws Exception{
		if (instance == null)
			instance = new KetNoiGetter();
		return instance;
	}


}
