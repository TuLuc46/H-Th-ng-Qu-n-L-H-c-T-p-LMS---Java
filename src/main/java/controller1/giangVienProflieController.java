package controller1;

import java.io.File;
import java.io.IOException;
import java.util.List;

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
import bogv.GiangVienBo;

/**
 * Servlet implementation class giangVienProflieController
 */
@WebServlet("/giangVienProflieController")
public class giangVienProflieController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public giangVienProflieController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		GiangVien gv = (GiangVien) session.getAttribute("gv");
		if (request.getContentLength() <= 0) {// Chay lan dau chua co du lieu
			RequestDispatcher rd = request.getRequestDispatcher("profileGV.jsp");
			rd.forward(request, response);
		} else {
			try {
				request.setCharacterEncoding("utf-8");
				response.setCharacterEncoding("utf-8");
				GiangVienBo gvb = new GiangVienBo();
				String tb = "";
				String tenfilecu = "";
				String mkCU = "";
				String mkMoi1 = "";
				String mkMoi2 = "";
				String anh = "";
				GiangVien a = (GiangVien) session.getAttribute("gv");
				String idGiangVien = a.getIdGiangVien();
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
				ServletFileUpload upload = new ServletFileUpload(fileItemFactory);

//				String dirUrl1 = request.getServletContext().getRealPath("") + File.separator + "img";
				tenfilecu = gvb.tenfilecu(gv.getIdGiangVien());

				List<FileItem> fileItems = upload.parseRequest(request);// Lấy về các đối tượng gửi lên
				for (FileItem item : fileItems) {
					if (!item.isFormField()) {// Nếu ko phải các control=>upfile lên
						// xử lý file
						anh = item.getName();
						if (!anh.equals("")) {
							// Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
							String dirUrl = request.getServletContext().getRealPath("") + File.separator + "images";
							File dir = new File(dirUrl);
							if (!dir.exists()) {// nếu ko có thư mục thì tạo ra
								dir.mkdir();
							}
							String dirUrlgv = request.getServletContext().getRealPath("") + File.separator + "images"
									+ File.separator + idGiangVien;
							System.out.println(dirUrlgv);
							File dirgv = new File(dirUrlgv);
							if (!dirgv.exists()) {// nếu ko có thư mục thì tạo ra
								dirgv.mkdir();
							}
							String fileImg = dirUrlgv + File.separator + anh;
							File file1 = new File(fileImg);// tạo file
							item.write(file1);// lưu file
							if (tenfilecu != null && !tenfilecu.isEmpty()) {
								String oldavta = request.getServletContext().getRealPath("") + File.separator + "images"
										+ File.separator + idGiangVien + File.separator + tenfilecu;
								File oldavta1 = new File(oldavta);
								System.out.println("xoa thanh cong " + tenfilecu);
								if (oldavta1.exists()) {
									oldavta1.delete();// xoa anh cu
								}
							}
						}
					} else {
						// Xử lý trường thông thường
						switch (item.getFieldName()) {
						case "txtmkCU":
							mkCU = item.getString("utf-8");
							break;
						case "txtmk1":
							mkMoi1 = item.getString("utf-8");
							break;
						case "txtmk2":
							mkMoi2 = item.getString("utf-8");
							break;
						}
					}
				}
				if (mkCU != null && mkMoi1 != null && mkMoi2 != null && !mkCU.isEmpty() && !mkMoi1.isEmpty()
						&& !mkMoi2.isEmpty()) {
					if (mkMoi1.equals(mkMoi2)) {
						int kq = gvb.doiMK(mkCU, mkMoi2, gv.getIdGiangVien());
						if (kq > 0)
							tb = "Đổi mật khẩu thành công.";
						else
							tb = "Đổi mật khẩu không thành công.";
					} else {
						tb = "Xác nhận mật khẩu không đúng!";
					}
				}
				if (anh != null && !anh.isEmpty()) {
					gvb.thaydoianh(anh, gv.getIdGiangVien());
					gv.setAnhDaiDien(anh);
					session.setAttribute("gv", gv);
					tb="Đổi Ảnh Đại Diện Thành Công";
				}
				request.setAttribute("submit", tb);
			} catch (Exception e) {
				// TODO: handle exception
			}
			RequestDispatcher rd = request.getRequestDispatcher("profileGV.jsp");
			rd.forward(request, response);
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

