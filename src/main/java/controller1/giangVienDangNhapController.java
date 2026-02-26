package controller1;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.GiangVien;
import bogv.GiangVienBo;
import nl.captcha.Captcha;

/**
 * Servlet implementation class giangVienDangNhapController
 */
@WebServlet("/giangVienDangNhapController")
public class giangVienDangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienDangNhapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String taikhoan= request.getParameter("txtTaiKhoan");
		String matkhau= request.getParameter("txtPassword");
		String tb =null;
		GiangVienBo gb = new GiangVienBo();
		GiangVien gv = null;
		HttpSession session= request.getSession();
		int d=0;
		
			if(session.getAttribute("dem")!=null) {
				d=(int) session.getAttribute("dem");
				if(d>2) {
					Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
					request.setCharacterEncoding("UTF-8");
					String answer = request.getParameter("answer");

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
						if( answer!=null &&!captcha.isCorrect(answer)) {
					RequestDispatcher rd = request.getRequestDispatcher("dangNhapUser.jsp");
					rd.forward(request, response);
					return;
						}
				}
			}

			if (taikhoan!= null && matkhau != null) {
				if(taikhoan.equals("") || matkhau.equals("")) {
					tb = "Vui lòng nhập đầy đủ thông tin.";
					request.setAttribute("tb", tb);
					RequestDispatcher rd = request.getRequestDispatcher("dangNhapUser.jsp");
					rd.forward(request, response);
					return;
				}
				try {
					 gv = gb.getDangNhap(taikhoan, matkhau);
					 if(gv!=null) {
							session= request.getSession();
							session.setAttribute("gv", gv);
							session.setAttribute("dem",0);
							response.sendRedirect("giangVienTrangChuController");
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
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
		request.setAttribute("tb", tb);
		RequestDispatcher rd = request.getRequestDispatcher("dangNhapUser.jsp");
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
