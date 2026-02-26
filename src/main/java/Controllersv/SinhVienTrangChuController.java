package Controllersv;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import beansv.ViewLichHocSinhVien;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienTrangChuController
 */
@WebServlet("/SinhVienTrangChuController")
public class SinhVienTrangChuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienTrangChuController() {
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
			HttpSession session = request.getSession();

			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			ArrayList<ViewLichHocSinhVien> dsLopHoc = svbo.getDanhSachLop(idSinhVien);
			request.setAttribute("dsLopHoc", dsLopHoc);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienTrangChu.jsp");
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
