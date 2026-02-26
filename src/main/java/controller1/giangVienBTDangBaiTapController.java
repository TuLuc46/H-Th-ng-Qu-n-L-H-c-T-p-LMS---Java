package controller1;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import bean.GiangVien;
import bean.Nhom;
import daogv.BaiTapDAO;
import daogv.NhomDao;

/**
 * Servlet implementation class giangVienBTDangBaiTapController
 */
@WebServlet("/giangVienBTDangBaiTapController")
public class giangVienBTDangBaiTapController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public giangVienBTDangBaiTapController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		HttpSession session = request.getSession();
		GiangVien gv = (GiangVien) session.getAttribute("gv");
		String idGV = gv.getIdGiangVien();
		NhomDao nDao = new NhomDao();
		String idLh = request.getParameter("idLopHoc");
		String huy = request.getParameter("huy");
		System.out.println(huy);
		if (idLh != null)
			session.setAttribute("idLh", idLh);
		else
			idLh = (String) session.getAttribute("idLh");
		List<Nhom> lstN = nDao.getListNhomByIdLop(idLh);
		request.setAttribute("lstN", lstN);
		if (request.getContentLength() <= 0 || huy != null) {// Chay lan dau chua co du lieu
			RequestDispatcher rd = request.getRequestDispatcher("giangvien/baitap/dangBaiTap.jsp");
			rd.forward(request, response);
		} else {
			String title = "";
			String content = "";
			String hanNopStr = "";
			LocalDateTime hanNop = null;
			String file = "";
//			DiskFileItemFactory factory = new DiskFileItemFactory();
			DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
			
//			String dirUrl1 = request.getServletContext().getRealPath("") + "uploads";
//			response.getWriter().println(dirUrl1);
			try {
				List<FileItem> fileItems = upload.parseRequest(request);// Lấy về các đối tượng gửi lên
				// duyệt qua các đối tượng gửi lên từ client gồm file và các control
				for (FileItem fileItem : fileItems) {
					if (!fileItem.isFormField()) {// Nếu ko phải các control=>upfile lên
						// xử lý file
						file = fileItem.getName();
						if (!file.equals("")) {
							// Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
							String dirUrl =request.getServletContext().getRealPath("") + "uploads/" + idLh;
							File dir = new File(dirUrl);
							if (!dir.exists()) {// nếu ko có thư mục thì tạo ra
								dir.mkdir();
							}
							String fileImg = dirUrl + File.separator + file;
							File file1 = new File(fileImg);// tạo file
							try {
								fileItem.write(file1);// lưu file
//					              System.out.println("UPLOAD THÀNH CÔNG...!");
								System.out.println("Đường dẫn lưu file là: " + dirUrl);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					} else// Neu la control
					{
						// Xử lý trường thông thường
						switch (fileItem.getFieldName()) {
						case "title":
							title = fileItem.getString("UTF-8");
							if (title == null || title.trim().isEmpty()) {
								String errorMessage = "Vui lòng nhập tiêu đề bài tập.";
								request.setAttribute("tb", errorMessage); // Sử dụng "tb" giống như trong JSP của bạn
								request.getRequestDispatcher("/path/to/dangBaiTap.jsp").forward(request, response);
								return; // Dừng việc xử lý tiếp theo nếu có lỗi
							}
							break;
						case "content":
							content = fileItem.getString("UTF-8");
							break;
						case "hanNop":
							hanNopStr = fileItem.getString();
							// hanNop = LocalDateTime.parse(hanNopStr);
							if (hanNopStr != null && !hanNopStr.trim().isEmpty()) {
								hanNop = LocalDateTime.parse(hanNopStr);
							} else {
								hanNop = null;
							}
							break;

						}
					}
				}

				// Them du lieu vao csdl
				LocalDateTime ngayDang = LocalDateTime.now();

				BaiTapDAO btdao = new BaiTapDAO();
				/*
				 * int maxid = btdao.getMaxIdBaiTap(); maxid += 1;
				 * 
				 * int totalLength = 50; String result = "BT" + String.format("%0" +
				 * (totalLength - 2 - String.valueOf(maxid).length()) + "d", 0) + maxid;
				 */

				String idbt = btdao.TaoIdBaiTap();
				System.out.println("--- Dữ liệu chuẩn bị INSERT ---");
				System.out.println("ID Bài tập (result): " + idbt);
				System.out.println("ID Giảng viên (idGV): " + idGV);
				System.out.println("ID Lớp học (idLh): " + idLh);
				System.out.println("Tiêu đề (title): " + title);
				System.out.println("Ngày đăng (ngayDang): " + ngayDang);
				System.out.println("Hạn nộp (hanNop): " + hanNop); // Có thể null
				System.out.println("Tên file (file): " + file); // Có thể rỗng
				System.out.println("Nội dung (content): " + content);
				System.out.println("-----------------------------");

				int kq = btdao.insertBaiTap(idbt, idGV, idLh, title, ngayDang, hanNop, file, content);
				if (kq != 0) {
					request.setAttribute("tb", "Đăng bài thành công.");
				} else {
					request.setAttribute("tb", "Đăng bài không thành công.");
				}
				RequestDispatcher rd = request.getRequestDispatcher("giangvien/baitap/dangBaiTap.jsp");
				rd.forward(request, response);
			} catch (FileUploadException e) {
				e.printStackTrace();
			}
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
