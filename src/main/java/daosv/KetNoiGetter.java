package daosv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import lombok.Getter;

public class KetNoiGetter {
	@Getter
	private Connection cnn;
	
	private KetNoiGetter() {
		String JDBC_URL = "jdbc:sqlserver://localhost:1433;databaseName=HQTHeThongHocTap;user=sa;password=123;encrypt=true;trustServerCertificate=true;"; 
		try {
		    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		    cnn = DriverManager.getConnection(JDBC_URL);
		} catch (ClassNotFoundException e) {
		    System.err.println("Không tìm thấy JDBC Driver!");
		} catch (SQLException e) {
		    System.err.println("Lỗi kết nối CSDL: " + e.getMessage());
		}

	}
	
	private static KetNoiGetter insstance = null;
	
	public static KetNoiGetter getInstance() {
		if(insstance == null) {
			insstance = new KetNoiGetter();
		}
		return insstance;
	}
}
