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

import bean.BaiTap;
import bean.DsSvNopBt;
import daogv.BaiTapDAO;
import daogv.DsNopBaiTapDAO;

/**
 * Servlet implementation class giangVienBTDanhSachNopBaiTapController
 */
@WebServlet("/giangVienBTDanhSachNopBaiTapController")
public class giangVienBTDanhSachNopBaiTapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienBTDanhSachNopBaiTapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String idLopHoc =(String) session.getAttribute("idLh");
		String idBaiTap = request.getParameter("idBt");
		DsNopBaiTapDAO nbtDao = new DsNopBaiTapDAO();
		
		BaiTapDAO btDao = new BaiTapDAO();
		BaiTap bt = btDao.getBaiTapByIdBaiTap(idBaiTap);
		request.setAttribute("bt", bt);
		
		List<DsSvNopBt> lst = nbtDao.getSinhVienNopBaiTapByidBaiTap(idBaiTap, idLopHoc);
		request.setAttribute("lstSvNbt", lst);
		RequestDispatcher rd = request.getRequestDispatcher("giangvien/baitap/dsNopBaiTap.jsp");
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
