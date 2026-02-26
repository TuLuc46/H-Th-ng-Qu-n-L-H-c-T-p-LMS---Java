package Controllersv;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import beansv.ThongBao;
import bosv.GiangVienBo;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienBangTinController
 */
@WebServlet("/SinhVienBangTinController")
public class SinhVienBangTinController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienBangTinController() {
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
			SinhVienBo svbo = new SinhVienBo();
			GiangVienBo gvbo = new GiangVienBo();
			LopHocBo lhbo = new LopHocBo();
			HttpSession session = request.getSession();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idLopHoc = request.getParameter("idLopHoc");

			if (idLopHoc == null || idLopHoc.isEmpty()) {
			    idLopHoc = (String) session.getAttribute("idLopHoc");
			} else {
			    session.setAttribute("idLopHoc", idLopHoc);
			}
			ArrayList<ThongBao> dsThongBao = lhbo.getThongBao(idLopHoc);
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idGiangVien = gvbo.getIdGiangVien(idLopHoc);
			String hoTenGiangVien = gvbo.getHoTenGiangVien(idGiangVien);
			String AnhDaiDienGV = gvbo.getAnhDaiDienGV(idGiangVien);
			request.setAttribute("AnhDaiDienGV", AnhDaiDienGV);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", tenLopHoc);
			request.setAttribute("hoTenGiangVien", hoTenGiangVien);
			request.setAttribute("dsThongBao", dsThongBao);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienBangTin.jsp");
			rd.forward(request, response);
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
