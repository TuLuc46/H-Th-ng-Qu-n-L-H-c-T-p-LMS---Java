package controller1;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.GiangVien;
import bean.LopHoc;
import daogv.LopHocDAO;

/**
 * Servlet implementation class giangVienTrangChuController
 */
@WebServlet("/giangVienTrangChuController")
public class giangVienTrangChuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienTrangChuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		LopHocDAO lhDao = new LopHocDAO();
		HttpSession session = request.getSession();
		GiangVien gv = (GiangVien)session.getAttribute("gv");
		List<LopHoc> lstLH = lhDao.getLopHocByIdGiangVien(gv.getIdGiangVien());
		session.setAttribute("lstLH", lstLH);
		
		RequestDispatcher rd = request.getRequestDispatcher("TrangChu.jsp");
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

