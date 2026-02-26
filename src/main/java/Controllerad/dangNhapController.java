package Controllerad;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import bean.Admin;
import boad.AdminBo;
import nl.captcha.Captcha;

/**
 * Servlet implementation class dangNhapController
 */
@WebServlet("/dangNhapController")
public class dangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpSer vlet#HttpServlet()
     */
    public dangNhapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String taikhoan= request.getParameter("txtTaiKhoan");
		String matkhau= request.getParameter("txtPassword");
		Admin a = null;
		String tb =null;
		HttpSession session= request.getSession();
		
		Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
		request.setCharacterEncoding("UTF-8");
		String answer = request.getParameter("answer");
		int d=0;
			if(answer==null) {
					tb="Vui lòng nhập capcha.";
			}else {
				if(answer.equals(""))
					tb="Vui lòng nhập capcha.";
				else{
					tb ="Capcha sai.";
				}
			}
			request.setAttribute("tb", tb);
			if(session.getAttribute("dem")!=null) {
				d=(int) session.getAttribute("dem");
				if(d>2 && answer!=null &&!captcha.isCorrect(answer)) {
					RequestDispatcher rd = request.getRequestDispatcher("dangNhap.jsp");
					rd.forward(request, response);
					return;
				}
			}
			
			if (taikhoan!= null && matkhau != null) {
				if(taikhoan.equals("") || matkhau.equals("")) {
					tb = "Vui lòng nhập đầy đủ thông tin.";
					request.setAttribute("tb", tb);
					RequestDispatcher rd = request.getRequestDispatcher("dangNhap.jsp");
					rd.forward(request, response);
					return;
				}
				AdminBo ab = new AdminBo();
				try {
					a= ab.getDangNhap(taikhoan, matkhau);
				} catch (Exception e) {
					System.out.println("loi o day");
					e.printStackTrace();
				}
			}
			
			if (a !=null && a.getIdAdmin()!=null && !a.getIdAdmin().equals("")) {
					System.out.println(a);
					session= request.getSession();
					session.setAttribute("admin",a);
					RequestDispatcher rd = request.getRequestDispatcher("trangChuAdminController");
					rd.forward(request, response);
					return;
			}
			else {
				tb = "Đăng nhập sai";
				request.setAttribute("tb",tb);
				if(session.getAttribute("dem")==null) {
					session.setAttribute("dem",0);
				}
				 d=(int) session.getAttribute("dem");d++;
				 session.setAttribute("dem", d);
			}
		
		request.setAttribute("tb", tb);
		RequestDispatcher rd = request.getRequestDispatcher("dangNhap.jsp");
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
