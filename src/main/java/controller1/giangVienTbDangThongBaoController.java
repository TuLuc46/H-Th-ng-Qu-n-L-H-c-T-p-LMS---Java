package controller1;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import bean.GiangVien;
import bogv.ThongBaoBo;

/**
 * Servlet implementation class giangVienTbDangThongBaoController
 */
@WebServlet("/giangVienTbDangThongBaoController")
public class giangVienTbDangThongBaoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public giangVienTbDangThongBaoController() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");
		response.setContentType("text/html; charset=UTF-8");
		HttpSession session = request.getSession();
		ThongBaoBo tbb = new ThongBaoBo();
		GiangVien gv = (GiangVien) session.getAttribute("gv");
		String idLopHoc = (String) session.getAttribute("idLh");
		String tb = "";
		if (request.getContentLength() <= 0) {// Chay lan dau chua co du lieu
			RequestDispatcher rd = request.getRequestDispatcher("giangvien/thongbao/dangThongBao.jsp");
			rd.forward(request, response);
		} else {

			try {
				String dirUrl = request.getServletContext().getRealPath("") + File.separator + "uploads";
				File dir1 = new File(dirUrl);
				if (!dir1.exists()) {// nếu ko có thư mục thì tạo ra
					dir1.mkdir();
				}
				// Cấu hình thư mục lưu file
				String folderPath = request.getServletContext().getRealPath("") + "uploads/" + idLopHoc;
				File dir = new File(folderPath);
				if (!dir.exists())
					dir.mkdirs(); // Tạo thư mục nếu chưa có

				// Chuẩn bị upload file
				DiskFileItemFactory factory = new DiskFileItemFactory();
				ServletFileUpload upload = new ServletFileUpload(factory);

				String namefile = null, TieuDe = null, NoiDungTB = null;
				String idThongBao = null;
				idThongBao = tbb.themidtb();
//				System.out.println(idThongBao);
				ArrayList<FileItem> items = (ArrayList<FileItem>) upload.parseRequest(request);
				for (FileItem item : items) {
					if (item.isFormField()) {
						String fieldName = item.getFieldName();
						String fieldValue = item.getString("UTF-8");

						if (fieldName.equals("tieude")) {
							TieuDe = fieldValue;
						} else if (fieldName.equals("noidung")) {
							NoiDungTB = fieldValue;
						}
					} else {
						if(TieuDe!= null && !TieuDe.isEmpty() ) {
						String filen = new File(item.getName()).getName();
						if (!filen.isEmpty()) {
							namefile = filen;
							String filePath = folderPath + File.separator + idThongBao;
							File dire = new File(filePath);
							if (!dire.exists())
								dire.mkdirs();

							String filePath1 = filePath + File.separator + namefile;
							File uploadedFile = new File(filePath1);
							item.write(uploadedFile);

							System.out.println("File đã lưu tại: " + filePath1);
							
						}
					}
					}
				}

				// Debug dữ liệu nhận được
				System.out.println(gv.getIdGiangVien());
				// Thêm vào database
				if(TieuDe!=null && !TieuDe.isEmpty()) {
				int kq = tbb.Them(idThongBao, namefile, TieuDe, NoiDungTB, idLopHoc, gv.getIdGiangVien());
				if(kq>0) {
					tb = "Đăng thông báo thành công.";
				}else {
					tb = "Đăng thông báo không thành công.";
				}
				}else {
					tb = "Đăng thông báo không thành công không có Tiêu Đề.";
				}
				request.setAttribute("tb", tb);
				// Chuyển hướng trang

			} catch (Exception e) {
				e.printStackTrace();
			}

			RequestDispatcher rd = request.getRequestDispatcher("giangvien/thongbao/dangThongBao.jsp");
			rd.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}

