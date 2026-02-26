package controller1;

import java.io.File;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.BaiTap;
import daogv.BaiTapDAO;

/**
 * Servlet implementation class giangVienBTNoiDungBaiTapController
 */
@WebServlet("/giangVienBTNoiDungBaiTapController")
public class giangVienBTNoiDungBaiTapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienBTNoiDungBaiTapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BaiTapDAO btDao = new BaiTapDAO();
		String idBaiTap =request.getParameter("idBt");
		BaiTap bt = btDao.getBaiTapByIdBaiTap(idBaiTap);
		String dirUrl1 = request.getServletContext().getRealPath("") + File.separator;
		
		request.setAttribute("url", dirUrl1);
		request.setAttribute("bt", bt);
		
		RequestDispatcher rd = request.getRequestDispatcher("giangvien/baitap/nd.jsp");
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
