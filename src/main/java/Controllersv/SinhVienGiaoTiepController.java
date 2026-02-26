package Controllersv;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Objects;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienGiaoTiepController
 */
@WebServlet("/SinhVienGiaoTiepController")
public class SinhVienGiaoTiepController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienGiaoTiepController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			LopHocBo lhbo = new LopHocBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
			String idLopHoc = request.getParameter("idLopHoc");

			String role = lhbo.KiemTraVaiTroNhomSinhVien(idLopHoc, idSinhVien);
			if(Objects.equals(role, "Trưởng Nhóm")) {
				response.sendRedirect("SinhVienTinNhanLopNhomTruongController?idLopHoc=" + URLEncoder.encode(idLopHoc, "UTF-8"));
			}else if(Objects.equals(role, "Thành Viên")) {
				response.sendRedirect("SinhVienTinNhanLopController?idLopHoc=" + URLEncoder.encode(idLopHoc, "UTF-8"));
			}else {
				response.sendRedirect("SinhVienTinNhanLopChuaCoNhomController?idLopHoc=" + URLEncoder.encode(idLopHoc, "UTF-8"));
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
