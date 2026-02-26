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
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import bean.GiangVien;
import bean.ViewTinNhan;
import bogv.GiangVienBo;
import bogv.LopHocBao;
import bogv.SinhVienBo;

/**
 * Servlet implementation class giangVienGiaoTiepController1
 */
@WebServlet("/giangVienGiaoTiepController1")
public class giangVienGiaoTiepController1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public giangVienGiaoTiepController1() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			LopHocBao lhbo = new LopHocBao();
			GiangVien gv = (GiangVien) session.getAttribute("gv");
			String idLopHoc = (String) session.getAttribute("idLh");
			String tenLh = (String) session.getAttribute("tenLh");

			String idSinhVien = (String) session.getAttribute("dnadmin");
			String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
//			System.out.println(AnhDaiDien);
			request.setAttribute("AnhDaiDien", AnhDaiDien);
			GiangVienBo gvbo = new GiangVienBo();
//          String AnhDaiDienGV = gvbo.getAnhDaiDienGV(idGV);
//          String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idbox = lhbo.getIdBoxGVNT(idLopHoc);
			ArrayList<ViewTinNhan> dsTinNhan = lhbo.getMessagesGVNT(idbox);

			if (dsTinNhan == null) {
				dsTinNhan = new ArrayList();
			}
			request.setAttribute("AnhDaiDienGV", gv.getAnhDaiDien());
			request.setAttribute("idGV", gv.getIdGiangVien());
			request.setAttribute("idBox", idbox);
			request.setAttribute("dsTinNhan", dsTinNhan);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", tenLh);
			RequestDispatcher rd = request.getRequestDispatcher("giangvien/giaotiep/GiaoTiepTruongNhom.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			GiangVien gv = (GiangVien) session.getAttribute("gv");
			String id = (String) session.getAttribute("dnadmin");
			LopHocBao lhbo = new LopHocBao();
			new SinhVienBo();
//			String idLopHoc = request.getParameter("idLopHoc");
			String idLopHoc = (String)session.getAttribute("idLh");
			String idBox = request.getParameter("idBox");
			if (idBox == null || idBox.trim().isEmpty()) {
				System.out.println("Lỗi: idBox không có giá trị hợp lệ!");
			}

			String NoiDungTinNhan = null;
			String fileDinhKem = null;
			if (request.getContentLength() <= 0) {
				RequestDispatcher rd = request.getRequestDispatcher("giangvien/giaotiep/GiaoTiepTruongNhom.jsp");
				rd.forward(request, response);
			} else {
				new DiskFileItemFactory();
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
				ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
				String var10000 = request.getServletContext().getRealPath("");
				String dirUrl1 = var10000 + File.separator + "Messages/Message" + idLopHoc;

				try {
					for (FileItem fileItem : upload.parseRequest(request)) {
						if (!fileItem.isFormField()) {
							fileDinhKem = fileItem.getName();
							if (!fileDinhKem.equals("")) {
//								var10000 = request.getServletContext().getRealPath("");
//								String dirUrl = var10000 + File.separator + "Messages/Message" + idLopHoc;
								File dir = new File(dirUrl1);
								if (!dir.exists()) {
									dir.mkdir();
								}

								String fileDK = dirUrl1 + File.separator + fileDinhKem;
								File file = new File(fileDK);

								try {
									fileItem.write(file);
								} catch (Exception e) {
									e.printStackTrace();
									request.setAttribute("message", "Lỗi khi tải ảnh lên!");
								}
							}
						} else {
							String tentk = fileItem.getFieldName();
							if (tentk.equals("message")) {
								NoiDungTinNhan = fileItem.getString("UTF-8");
							}
						}
					}

					if (NoiDungTinNhan != null && !NoiDungTinNhan.trim().isEmpty()
							|| fileDinhKem != null && !fileDinhKem.trim().isEmpty()) {
						String idTinNhan = lhbo.TaoIdMessage();
						lhbo.insertMessageClassFile(idTinNhan, gv.getIdGiangVien(), NoiDungTinNhan, fileDinhKem, idBox);
						request.setAttribute("idBox", idBox);
						response.sendRedirect("giangVienGiaoTiepController1?idLopHoc=" + idLopHoc);
						return;
					}
				} catch (FileUploadException e) {
					e.printStackTrace();
				}

				RequestDispatcher rd = request.getRequestDispatcher("giangvien/giaotiep/GiaoTiepTruongNhom.jsp");
				rd.forward(request, response);
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Lỗi xảy ra: " + e.getMessage());
		}
	}

}

