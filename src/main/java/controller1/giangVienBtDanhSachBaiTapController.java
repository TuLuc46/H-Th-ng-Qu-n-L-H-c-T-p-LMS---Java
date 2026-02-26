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
import daogv.BaiTapDAO;

/**
 * Servlet implementation class giangVienBtDanhSachBaiTapController
 */
@WebServlet("/giangVienBtDanhSachBaiTapController")
public class giangVienBtDanhSachBaiTapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienBtDanhSachBaiTapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String idLh = request.getParameter("idLopHoc");
		BaiTapDAO btDao = new BaiTapDAO();
		if(idLh!=null) 
			session.setAttribute("idLh", idLh);
		else
			idLh =(String) session.getAttribute("idLh");
		
		String deleteIdBt = request.getParameter("Xoa");
		if (deleteIdBt != null) {
            boolean isDeleted = btDao.deleteBaiTapById(deleteIdBt);
            if (isDeleted) {
                request.setAttribute("tbxoa", "Xóa bài tập thành công.");
            } else {
                request.setAttribute("tbxoa", "Xóa bài tập thất bại.");
            }
        }
		
		String idLopHoc = (String) session.getAttribute("idLh");
		List<BaiTap> lstBt = btDao.getListBaiTapByIdLopHoc(idLopHoc);
		request.setAttribute("lstBt", lstBt);
		RequestDispatcher rd = request.getRequestDispatcher("giangvien/baitap/dsBaiTap.jsp");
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
