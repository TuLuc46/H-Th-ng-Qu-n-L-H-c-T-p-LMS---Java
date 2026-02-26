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

import beansv.ViewThongTinSinhVienNhom;
import bosv.GiangVienBo;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienDanhSachController
 */
@WebServlet("/SinhVienDanhSachController")
public class SinhVienDanhSachController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienDanhSachController() {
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
			GiangVienBo gvbo = new GiangVienBo();
			LopHocBo lhbo = new LopHocBo();
			SinhVienBo svbo = new SinhVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idLopHoc = request.getParameter("idLopHoc");
			String idNhom = lhbo.getIDNhom(idLopHoc, idSinhVien);
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String tenGiangVien = gvbo.getHoTenGiangVien(gvbo.getidGiangVienCuaLop(idLopHoc));
			int soLuongThanhVienLop = lhbo.demSoLuongThanhVienLop(idLopHoc);
			ArrayList<ViewThongTinSinhVienNhom> dsHoTenSinhVienLop = lhbo.getDanhSachSinhVienLop(idLopHoc);
			request.setAttribute("dsHoTenSinhVienLop", dsHoTenSinhVienLop);
			request.setAttribute("soThanhVien", soLuongThanhVienLop);
			request.setAttribute("hoTenGiangVien", tenGiangVien);
			request.setAttribute("tenLopHoc", tenLopHoc);
			request.setAttribute("idLopHoc", idLopHoc);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienDanhSach.jsp");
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

