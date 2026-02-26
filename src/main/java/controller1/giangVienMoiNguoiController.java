package controller1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.SinhVien;
import bogv.LopHocBao;

/**
 * Servlet implementation class giangVienMoiNguoiController
 */
@WebServlet("/giangVienMoiNguoiController")
public class giangVienMoiNguoiController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienMoiNguoiController() {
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
			LopHocBao lhbo= new LopHocBao();

			HttpSession session=request.getSession();
			String idlophoc=(String) session.getAttribute("idLh");
//			ArrayList<SinhVien> dsSv=lhbo.DanhSach(idlophoc);
			ArrayList<SinhVien> dsSv=lhbo.DanhSachSapXep(idlophoc);
			if(dsSv!=null) {
			System.out.println(idlophoc);
			session.setAttribute("soluong",dsSv.size());
			session.setAttribute("dsSV",dsSv);
			Map<String, String> dsTenNhom = new HashMap<>();
			for (SinhVien sv : dsSv) {
			    String tenNhom = lhbo.TimNhom(sv.getIdSinhVien(),idlophoc );
			    dsTenNhom.put(sv.getIdSinhVien(), tenNhom);
			}
			session.setAttribute("dsTenNhom", dsTenNhom);
			RequestDispatcher rd=request.getRequestDispatcher("giangvien/moinguoi/moiNguoi.jsp");
			rd.forward(request, response);
			}else {
				System.out.println("Ko có");
			}
		} catch (Exception e) {
			System.out.println("loi");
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

