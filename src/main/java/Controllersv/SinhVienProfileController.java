package Controllersv;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import beansv.SinhVien;
import bosv.SinhVienBo;

@WebServlet("/SinhVienProfileController")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
		maxFileSize = 1024 * 1024 * 10, // 10MB
		maxRequestSize = 1024 * 1024 * 50 // 50MB
)
public class SinhVienProfileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "uploads";

	public SinhVienProfileController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
			SinhVien sv = svbo.getThongTinSinhVien(idSinhVien);
			String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
			request.setAttribute("AnhDaiDien", AnhDaiDien);
			request.setAttribute("thongTinSinhVien", sv);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienProfile.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
			String mkcu = request.getParameter("mkcu");
			String mkmoi = request.getParameter("mkmoi");
			String xnmkmoi = request.getParameter("xnmkmoi");

			if (!mkcu.isEmpty() && !mkmoi.isEmpty() && !xnmkmoi.isEmpty() && mkmoi.contains(xnmkmoi)) {
				svbo.updateMatKhauSinhVien(idSinhVien, xnmkmoi);
			}

			String uploadPath = getServletContext().getRealPath("") + File.separator + "images/image" + idSinhVien;
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists())
				uploadDir.mkdir();

			Part filePart = request.getPart("avatar");
			String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

			if (fileName != null && !fileName.isEmpty()) {
				// Lấy ảnh cũ từ database
				String oldAvatar = svbo.getAnhDaiDien(idSinhVien);
				if (oldAvatar != null && !oldAvatar.isEmpty()) {
					File oldFile = new File(uploadPath + File.separator + oldAvatar);
					if (oldFile.exists()) {
						oldFile.delete(); // Xóa ảnh cũ
					}
				}

				// Lưu ảnh mới
				String filePath = uploadPath + File.separator + fileName;
				filePart.write(filePath);
				svbo.updateAnhDaiDienSinhVien(idSinhVien, fileName);
			}

			response.sendRedirect("SinhVienProfileController");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
