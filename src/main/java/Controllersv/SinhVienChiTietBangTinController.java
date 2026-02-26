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
 * Servlet implementation class SinhVienChiTietBangTinController
 */
@WebServlet("/SinhVienChiTietBangTinController")
public class SinhVienChiTietBangTinController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienChiTietBangTinController() {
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
			SinhVienBo svbo = new SinhVienBo();
			GiangVienBo gvbo = new GiangVienBo();
			LopHocBo lhbo = new LopHocBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idThongBao = request.getParameter("idThongBao");	
			String idLopHoc = request.getParameter("idLopHoc");
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idGiangVien = gvbo.getIdGiangVien(idLopHoc);
			String hoTenGiangVien = gvbo.getHoTenGiangVien(idGiangVien);
			String AnhDaiDienGV = gvbo.getAnhDaiDienGV(idGiangVien);
			ArrayList<ThongBao> dsThongBao = lhbo.getNoiDungThongBao(idThongBao);
			request.setAttribute("AnhDaiDienGV",AnhDaiDienGV );
			request.setAttribute("idThongBao", idThongBao);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", tenLopHoc);
			request.setAttribute("hoTenGiangVien", hoTenGiangVien);
			request.setAttribute("dsThongBao", dsThongBao);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienChiTietBangTin.jsp");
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

