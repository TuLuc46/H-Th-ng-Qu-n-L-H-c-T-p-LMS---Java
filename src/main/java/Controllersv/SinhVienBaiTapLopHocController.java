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

import beansv.BaiTap;
import beansv.ThongBao;
import bosv.GiangVienBo;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienBaiTapLopHocController
 */
@WebServlet("/SinhVienBaiTapLopHocController")
public class SinhVienBaiTapLopHocController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienBaiTapLopHocController() {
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
			LopHocBo lhbo = new LopHocBo();
			GiangVienBo gvbo = new GiangVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
			String idLopHoc = request.getParameter("idLopHoc");
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            String hoTen = svbo.getHoTenSinhVien(idSinhVien);
            ArrayList<BaiTap> dsBaiTap = lhbo.getBaiTap(idLopHoc);
            String  getIdGiangVien = gvbo.getIdGiangVienBaiTap(idLopHoc);
            String AnhDaiDienGV = gvbo.getAnhDaiDienGV(getIdGiangVien);
            String hoTenGiangVien = gvbo.getHoTenGiangVien(getIdGiangVien);
            request.setAttribute("AnhDaiDienGV", AnhDaiDienGV);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", tenLopHoc);
            request.setAttribute("hoTen", hoTen);
			request.setAttribute("hoTenGiangVien", hoTenGiangVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
            request.setAttribute("dsBaiTap", dsBaiTap);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienBaiTapLopHoc.jsp");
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
