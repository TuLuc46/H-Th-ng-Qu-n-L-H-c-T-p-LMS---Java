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

import beansv.Nhom;
import beansv.ViewNhom;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienTaoHoacXinVaoNhomController
 */
@WebServlet("/SinhVienTaoHoacXinVaoNhomController")
public class SinhVienTaoHoacXinVaoNhomController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienTaoHoacXinVaoNhomController() {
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
			LopHocBo lhbo = new LopHocBo();
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idLopHoc = request.getParameter("idLopHoc");
			String idNhom = request.getParameter("idNhom");
			if(idLopHoc != null && idNhom != null && idSinhVien != null) {
				boolean kqUpdate = lhbo.updateSinhVienNhom(idSinhVien, idLopHoc, "Thành Viên", idNhom, false);
				if(kqUpdate) {
//					System.out.println("Cập nhật thành công");
				}
			}
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			ArrayList<ViewNhom> dsNhom = lhbo.getDanhSachNhom(idLopHoc);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("dsNhom", dsNhom);
			request.setAttribute("tenLopHoc", tenLopHoc);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienTaoHoacXinVaoNhom.jsp");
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
