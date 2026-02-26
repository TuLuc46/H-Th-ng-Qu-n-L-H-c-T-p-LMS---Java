package daogv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KetNoiGetter {
	public Connection cn = null;
	public void ConnectionDB() throws SQLException, ClassNotFoundException {
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		String url = "jdbc:sqlserver://localhost:1433;databaseName=HQTHeThongHocTap;user=sa; password=123; encrypt=true; trustServerCertificate=true";
		cn = DriverManager.getConnection(url);
		System.out.print("Da ket noi.");
	}
//	private static final String JDBC_URL = "jdbc:sqlserver://HUYNGUYEN.MSSQLSERVER1:1433;databaseName=HQTHeThongHocTap;user=sa;password=123;encrypt=true;trustServerCertificate=true;"; 
//	// 0. Khai báo các hàm, thuộc tính như bình thường
//	Connection cnn;
//	
//	public Connection getCnn() {
//		return this.cnn;
//	}
//	
//	// 1. Tạo constructor PRIVATE
//	private KetNoiGetter() {
//		try {
//			cnn = DriverManager.getConnection(JDBC_URL);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} 
//	}
//	
//	// 2. Khai báo biến instance
//	private static KetNoiGetter instance = null;
//	
//	// 3. Khai báo hàm getInstance
//	public static KetNoiGetter getInstance() {
//		if (instance == null) {
//			instance = new KetNoiGetter();
//		}
//		return instance;
//	}
}
