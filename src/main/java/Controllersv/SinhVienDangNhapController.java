package Controllersv;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import beansv.SinhVien;
import bosv.SinhVienBo;
import nl.captcha.Captcha;

/**
 * Servlet implementation class SinhVienDangNhapController
 */
@WebServlet("/SinhVienDangNhapController")
public class SinhVienDangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SinhVienDangNhapController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");

			String error = null;
			String user = request.getParameter("txtTaiKhoan");
			String pass = request.getParameter("txtPassword");
			SinhVienBo svbo = new SinhVienBo();
			HttpSession session = request.getSession();
			if (session.getAttribute("dem") == null) {
				session.setAttribute("dem", 0);
			}
			String hoTen = "";
			int dem = (int) session.getAttribute("dem");
			if (user != null && pass != null) {
				String kt = svbo.getDangNhap(user, pass);
				hoTen = svbo.getHoTenSinhVien(kt);
				if (kt != null) { // Đăng nhập đúng
					Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);

					if (dem < 3) {
						session.setAttribute("hoTen", hoTen);
						session.setAttribute("dnadmin", kt);
						response.sendRedirect("SinhVienTrangChuController");
						return;
					} else {
						String answer = request.getParameter("answer");
						if (captcha != null && captcha.isCorrect(answer)) {
							session.setAttribute("hoTen", hoTen);
							session.setAttribute("dnadmin", kt);
							response.sendRedirect("SinhVienTrangChuController");
							return;
						} else {
							error = "Captcha không đúng!";
						}
					}
				} else { // Đăng nhập sai
					dem++;
					session.setAttribute("dem", dem);

					if (dem >= 3) {
						Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
						String answer = request.getParameter("answer");

						if (answer == null || answer.trim().isEmpty()) {
							error = "Vui lòng nhập captcha!";
						} else if (captcha != null && captcha.isCorrect(answer)) {
							error = "Captcha đúng, nhưng tài khoản/mật khẩu không chính xác.";
						} else {
							error = "Captcha không đúng!";
						}
					} else {
						error = "Thông tin đăng nhập không đúng!";
					}
				}
			}

			request.setAttribute("error", error);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienDangNhap.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

