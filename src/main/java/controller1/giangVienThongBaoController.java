package controller1;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.GiangVien;
import bean.ThongBao;
import bogv.ThongBaoBo;

/**
 * Servlet implementation class giangVienThongBaoController
 */
@WebServlet("/giangVienThongBaoController")
public class giangVienThongBaoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public giangVienThongBaoController() {
		super();
		// TODO Auto-generated constructor stub
	}
	private void deleteRecursively(File file) {
	    if (file.isDirectory()) {
	        File[] children = file.listFiles();
	        if (children != null) {
	            for (File child : children) {
	                deleteRecursively(child);  // Gọi đệ quy
	            }
	        }
	    }
	    boolean deleted = file.delete();
	    System.out.println("Xóa " + file.getAbsolutePath() + ": " + deleted);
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
			response.setContentType("text/html; charset=UTF-8");
			ThongBaoBo tbb = new ThongBaoBo();
			HttpSession session = request.getSession();
			String idLh = request.getParameter("idLopHoc");
			String tenLh = request.getParameter("tenLh");
			if (idLh != null) {
				session.setAttribute("idLh", idLh);
				session.setAttribute("tenLh", tenLh);
			} else {
				idLh = (String) session.getAttribute("idLh");
				tenLh = (String) session.getAttribute("tenLh");
			}
			String ct = request.getParameter("ChiTiet");

			GiangVien gv = (GiangVien) session.getAttribute("gv");
			String idLopHoc = (String) session.getAttribute("idLh");
			String xoa = request.getParameter("Xoa");

			ArrayList<ThongBao> ds = tbb.getds(gv.getIdGiangVien(), idLopHoc);
			session.setAttribute("DSThongBao", ds);
			// them
			if ((String) session.getAttribute("AnhDaiDien") == null) {
				System.out.println("ko co anh dai dien");
			} else {
				System.out.println((String) session.getAttribute("AnhDaiDien"));
			}

			if (ct != null && !ct.isEmpty()) {
				ds = tbb.TBCT(ct);
				session.setAttribute("CTThongBao", ds);
				RequestDispatcher rd = request.getRequestDispatcher("giangvien/thongbao/chiTietThongBao.jsp");
				rd.forward(request, response);
				return;
			}
			if (xoa != null && !xoa.isEmpty()) {
				tbb.Xoa(xoa);
				ds = tbb.getds(gv.getIdGiangVien(), idLopHoc);
				session.setAttribute("DSThongBao", ds);
				String folderPath = request.getServletContext().getRealPath("") +"uploads"+File.separator + idLopHoc+File.separator + xoa;
				System.out.println(folderPath);
				File dir = new File(folderPath);
				if (dir.exists()) {
					 deleteRecursively(dir);
				}

				RequestDispatcher rd = request.getRequestDispatcher("giangvien/thongbao/dsThongBao.jsp");
				rd.forward(request, response);
				return;
			}

			RequestDispatcher rd = request.getRequestDispatcher("giangvien/thongbao/dsThongBao.jsp");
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
